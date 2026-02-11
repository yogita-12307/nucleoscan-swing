import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;

public class GenomeAnalysisApp {

    /* ================= INPUT WINDOW ================= */
    public static class InputWindow extends JFrame {

        JTextArea refArea = new JTextArea();
        JTextArea sampleArea = new JTextArea();

        public InputWindow() {

            setTitle("Genome Analysis – Input");
            setSize(900,520);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            setLayout(new BorderLayout(10,10));

            JPanel inputPanel = new JPanel(new GridLayout(1,2,10,10));
            refArea.setBorder(BorderFactory.createTitledBorder("Reference Genome (FASTA)"));
            sampleArea.setBorder(BorderFactory.createTitledBorder("Sample Genomes (Multiple FASTA)"));

            inputPanel.add(new JScrollPane(refArea));
            inputPanel.add(new JScrollPane(sampleArea));

            JButton analyzeBtn = new JButton("Analyze Genome");
            JButton clearBtn   = new JButton("Clear");

            analyzeBtn.addActionListener(e ->
                new ResultWindow(refArea.getText(), sampleArea.getText())
            );

            clearBtn.addActionListener(e -> {
                refArea.setText("");
                sampleArea.setText("");
            });

            JPanel buttonPanel = new JPanel();
            buttonPanel.add(analyzeBtn);
            buttonPanel.add(clearBtn);

            add(inputPanel, BorderLayout.CENTER);
            add(buttonPanel, BorderLayout.SOUTH);

            setLocationRelativeTo(null);
            setVisible(true);
        }
    }

    /* ================= RESULT WINDOW ================= */
    public static class ResultWindow extends JFrame {

        JTable statsTable, orfTable, codonTable, mutationTable;
        GCSkewPanel gcSkewPanel = new GCSkewPanel();

        public ResultWindow(String refText, String sampleText) {

            setTitle("Genome Analysis – Results");
            setSize(1100,700);
            setLayout(new BorderLayout(10,10));

            statsTable    = table("ID","Length","A","T","G","C","GC %","AT %");
            orfTable      = table("ORF Sequence");
            codonTable    = table("Codon","Count");
            mutationTable = table("Sample","Position","Type","Change");

            JTabbedPane tabs = new JTabbedPane();
            tabs.add("Genome Statistics", new JScrollPane(statsTable));
            tabs.add("ORFs", new JScrollPane(orfTable));
            tabs.add("Codon Usage", new JScrollPane(codonTable));
            tabs.add("Mutations", new JScrollPane(mutationTable));
            tabs.add("GC Skew Plot", gcSkewPanel);

            add(tabs, BorderLayout.CENTER);

            analyze(refText, sampleText);

            setLocationRelativeTo(null);
            setVisible(true);
        }

        /* ================= ANALYSIS ================= */
        void analyze(String refInput, String sampleInput) {

            Map<String,String> refMap = parseFASTA(refInput);
            Map<String,String> samples = parseFASTA(sampleInput);

            if(refMap.isEmpty() || samples.isEmpty()){
                JOptionPane.showMessageDialog(this,"Invalid FASTA input");
                return;
            }

            String refSeq = refMap.values().iterator().next();

            refMap.forEach((id,seq)->{
                stats("REF:"+id, seq);
                detectORF(seq);
                codonUsage(seq);
                gcSkewPanel.setDNA(seq);
            });

            samples.forEach((id,seq)->{
                stats("SAMPLE:"+id, seq);
                mutation(id, refSeq, seq);
            });
        }

        /* ================= FASTA ================= */
        Map<String,String> parseFASTA(String in){
            Map<String,String> map=new LinkedHashMap<>();
            String h=null; StringBuilder s=new StringBuilder();

            for(String l:in.split("\\R")){
                if(l.startsWith(">")){
                    if(h!=null) map.put(h, clean(s));
                    h=l.substring(1).trim();
                    s=new StringBuilder();
                } else s.append(l.trim());
            }
            if(h!=null) map.put(h, clean(s));
            return map;
        }

        String clean(CharSequence d){
            return d.toString().toUpperCase().replaceAll("[^ATGC]","");
        }

        /* ================= STATS ================= */
        void stats(String id,String d){
            int A=0,T=0,G=0,C=0;
            for(char c:d.toCharArray()){
                if(c=='A')A++; if(c=='T')T++;
                if(c=='G')G++; if(c=='C')C++;
            }
            ((DefaultTableModel)statsTable.getModel()).addRow(
                new Object[]{id,d.length(),A,T,G,C,
                    (G+C)*100.0/d.length(),
                    (A+T)*100.0/d.length()}
            );
        }

        /* ================= ORF ================= */
        void detectORF(String d){
            DefaultTableModel m=(DefaultTableModel)orfTable.getModel();
            for(int i=0;i<d.length()-2;i++){
                if(d.startsWith("ATG",i)){
                    for(int j=i+3;j<d.length()-2;j+=3){
                        if(d.substring(j,j+3).matches("TAA|TAG|TGA")){
                            m.addRow(new Object[]{d.substring(i,j+3)});
                            break;
                        }
                    }
                }
            }
        }

        /* ================= CODON ================= */
        void codonUsage(String d){
            Map<String,Integer> map=new HashMap<>();
            for(int i=0;i<d.length()-2;i+=3)
                map.merge(d.substring(i,i+3),1,Integer::sum);

            DefaultTableModel t=(DefaultTableModel)codonTable.getModel();
            map.forEach((k,v)->t.addRow(new Object[]{k,v}));
        }

        /* ================= MUTATION ================= */
        void mutation(String id,String r,String s){
            DefaultTableModel m=(DefaultTableModel)mutationTable.getModel();
            int n=Math.min(r.length(),s.length());
            for(int i=0;i<n;i++)
                if(r.charAt(i)!=s.charAt(i))
                    m.addRow(new Object[]{id,i+1,"Substitution",
                            r.charAt(i)+" → "+s.charAt(i)});
        }

        JTable table(String... c){
            return new JTable(new DefaultTableModel(c,0));
        }
    }

    /* ================= GC SKEW PANEL (WITH SCALE) ================= */
    static class GCSkewPanel extends JPanel {

        String dna="";
        int window=50;

        void setDNA(String d){ dna=d; repaint(); }

        protected void paintComponent(Graphics g){
            super.paintComponent(g);
            if(dna.isEmpty()) return;

            Graphics2D g2=(Graphics2D)g;
            g2.setStroke(new BasicStroke(2));

            int w=getWidth()-100;
            int h=getHeight()-100;
            int x0=60;
            int y0=getHeight()/2;

            // Axes
            g2.drawLine(x0,40,x0,getHeight()-40);
            g2.drawLine(x0,y0,getWidth()-20,y0);

            // Labels
            g2.drawString("Genome Position (bp)", getWidth()/2-60, getHeight()-10);
            g2.drawString("GC Skew (G-C / G+C)", 5, 20);

            // Scale
            g2.drawString("+1", x0-30, 50);
            g2.drawString("0",  x0-20, y0+5);
            g2.drawString("-1", x0-30, getHeight()-50);

            // Zero line
            g2.setColor(Color.LIGHT_GRAY);
            g2.drawLine(x0,y0,getWidth()-20,y0);
            g2.setColor(Color.BLACK);

            // Legend
            g2.drawString("Window size: " + window + " bp", getWidth()-180, 30);
            g2.drawString("Above 0: G-rich", getWidth()-180, 45);
            g2.drawString("Below 0: C-rich", getWidth()-180, 60);

            double px=x0, py=y0;

            for(int i=0;i<dna.length()-window;i+=window){
                int G=0,C=0;
                for(int j=i;j<i+window;j++){
                    if(dna.charAt(j)=='G')G++;
                    if(dna.charAt(j)=='C')C++;
                }
                double skew=(G+C==0)?0:(double)(G-C)/(G+C);

                double x=x0+(i*w/(double)dna.length());
                double y=y0-skew*(h/2);

                g2.drawLine((int)px,(int)py,(int)x,(int)y);
                px=x; py=y;
            }
        }
    }

    public static void main(String[] args){
        SwingUtilities.invokeLater(InputWindow::new);
    }
}
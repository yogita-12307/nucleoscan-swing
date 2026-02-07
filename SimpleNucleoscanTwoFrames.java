import javax.swing.*;
import java.awt.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;

public class SimpleNucleoscanTwoFrames {

    /* -------------------- FRAME 1 DATA -------------------- */
    File referenceFile;
    File inputFile;

    JFrame selectionFrame;
    JLabel statusLabel;

    /* -------------------- PROGRAM START -------------------- */
    public static void main(String[] args) {
        new SimpleNucleoscanTwoFrames().showSelectionFrame();
    }

    /* -------------------- FRAME 1 -------------------- */
    void showSelectionFrame() {

        selectionFrame = new JFrame("Step 1 - Select Files");
        selectionFrame.setSize(500, 200);
        selectionFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        selectionFrame.setLayout(new FlowLayout());

        JButton refButton = new JButton("Choose Reference File");
        JButton inputButton = new JButton("Choose Input File");
        JButton analyzeButton = new JButton("Analyze");

        statusLabel = new JLabel("Select both files");

        selectionFrame.add(refButton);
        selectionFrame.add(inputButton);
        selectionFrame.add(analyzeButton);
        selectionFrame.add(statusLabel);

        refButton.addActionListener(e -> chooseReferenceFile());
        inputButton.addActionListener(e -> chooseInputFile());
        analyzeButton.addActionListener(e -> openResultFrame());

        selectionFrame.setVisible(true);
    }

    void chooseReferenceFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(selectionFrame) == JFileChooser.APPROVE_OPTION) {
            referenceFile = chooser.getSelectedFile();
            statusLabel.setText("Reference file selected");
        }
    }

    void chooseInputFile() {
        JFileChooser chooser = new JFileChooser();
        if (chooser.showOpenDialog(selectionFrame) == JFileChooser.APPROVE_OPTION) {
            inputFile = chooser.getSelectedFile();
            statusLabel.setText("Input file selected");
        }
    }

    /* -------------------- FRAME 2 -------------------- */
    void openResultFrame() {

        if (referenceFile == null || inputFile == null) {
            statusLabel.setText("Please select both files first");
            return;
        }

        selectionFrame.dispose(); // close frame 1

        JFrame resultFrame = new JFrame("Step 2 - Results");
        resultFrame.setSize(500, 300);
        resultFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        resultFrame.setLayout(new BorderLayout());

        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);
        resultFrame.add(new JScrollPane(resultArea), BorderLayout.CENTER);

        try {
            String ref = readFile(referenceFile);
            String seq = readFile(inputFile);

            int mismatches = 0;
            for (int i = 0; i < ref.length() && i < seq.length(); i++) {
                if (ref.charAt(i) != seq.charAt(i)) {
                    mismatches++;
                }
            }

            String result = "";
            result += "Reference length: " + ref.length() + "\n";
            result += "Input length: " + seq.length() + "\n";
            result += "Mismatches: " + mismatches + "\n";

            if (seq.length() % 3 == 0) {
                result += "No frame shift detected\n";
            } else {
                result += "Frame shift detected\n";
            }

            resultArea.setText(result);

        } catch (IOException e) {
            resultArea.setText("Error reading files");
        }

        resultFrame.setVisible(true);
    }

    /* -------------------- FILE READER -------------------- */
    String readFile(File file) throws IOException {
        List<String> lines = Files.readAllLines(file.toPath());
        String sequence = "";

        for (String line : lines) {
            if (!line.startsWith(">")) {
                sequence += line.trim();
            }
        }
        return sequence.toUpperCase();
    }
}

SimpleNucleoscan
A simple Java-based desktop application for comparing nucleotide sequences and detecting frame shifts and mismatches.
Overview
SimpleNucleoscan is a two-frame GUI application that allows users to compare a reference DNA/RNA sequence with an input sequence. The tool identifies mismatches between sequences and detects potential frame shift mutations by analyzing sequence length divisibility by three (the codon length).
Features

File Selection Interface: User-friendly GUI for selecting reference and input sequence files
FASTA Format Support: Reads sequences from FASTA-formatted files (ignores header lines starting with >)
Mismatch Detection: Counts nucleotide mismatches between reference and input sequences
Frame Shift Detection: Identifies potential frame shifts based on sequence length analysis
Results Display: Shows comprehensive analysis results in a scrollable text area

Requirements

Java Development Kit (JDK) 8 or higher
Java Swing (included in standard JDK)

Installation

Clone or download this repository
Ensure you have JDK installed on your system
Compile the Java file:

bash   javac SimpleNucleoscanTwoFrames.java
Usage
Running the Application
bashjava SimpleNucleoscanTwoFrames
Step-by-Step Instructions

Launch the Application: Run the program to open the file selection window
Select Reference File: Click "Choose Reference File" and select your reference sequence file
Select Input File: Click "Choose Input File" and select the sequence you want to analyze
Analyze: Click the "Analyze" button to process the sequences
View Results: The results window will display:

Reference sequence length
Input sequence length
Number of mismatches
Frame shift detection status



Input File Format
The application accepts FASTA-formatted text files:
>Sequence Header
ATCGATCGATCG
TACGTACGTACG

Lines starting with > are treated as headers and ignored
Sequence data should be on subsequent lines
Case-insensitive (all sequences are converted to uppercase)

Example Output
Reference length: 120
Input length: 121
Mismatches: 5
Frame shift detected
How It Works
Mismatch Detection
The program compares each nucleotide position between the reference and input sequences, counting positions where the nucleotides differ.
Frame Shift Detection
Frame shifts are detected by checking if the sequence length is divisible by 3:

No frame shift: Sequence length % 3 = 0
Frame shift detected: Sequence length % 3 ≠ 0

This works because genetic codons are triplets of nucleotides, so a properly framed sequence should have a length divisible by 3.
Architecture
The application uses a two-frame design pattern:

Frame 1 (Selection Frame): File selection interface
Frame 2 (Results Frame): Analysis results display

Limitations

Only compares sequences up to the length of the shorter sequence
Does not perform alignment or gap analysis
Frame shift detection is basic and assumes complete coding sequences
No support for ambiguous nucleotide codes

Future Enhancements
Potential improvements could include:

Sequence alignment capabilities
Support for multiple sequence formats (GenBank, etc.)
More sophisticated frame shift analysis
Export results to file
Visualization of mismatch positions
Codon-level analysis
Translation to amino acid sequences

License
This project is provided as-is for educational and research purposes.
Contributing
Contributions, issues, and feature requests are welcome. Feel free to fork this repository and submit pull requests.
Author
Created as a simple nucleotide sequence analysis tool.

Note: This tool is intended for educational purposes and basic sequence comparison. For production bioinformatics work, consider using established tools like BLAST, Clustal Omega, or BioPython.

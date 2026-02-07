# SimpleNucleoscan

A simple Java-based desktop application for comparing nucleotide sequences and detecting frame shifts and mismatches.

## Overview

SimpleNucleoscan is a two-frame GUI application that allows users to compare a reference DNA/RNA sequence with an input sequence. The tool identifies mismatches between sequences and detects potential frame shift mutations by analyzing sequence length divisibility by three (the codon length).
## Screenshots
First Frame
<img width="604" height="236" alt="Screenshot 2026-02-07 230153" src="https://github.com/user-attachments/assets/f93b4632-63f5-46d4-8129-ea090585a805" />

Second Frame
<img width="606" height="367" alt="image" src="https://github.com/user-attachments/assets/b6c21503-b74d-4f66-bbca-47e89b6e176b" />


## Features

- File Selection Interface: User-friendly GUI for selecting reference and input sequence files  
- FASTA Format Support: Reads sequences from FASTA-formatted files (ignores header lines starting with >)  
- Mismatch Detection: Counts nucleotide mismatches between reference and input sequences  
- Frame Shift Detection: Identifies potential frame shifts based on sequence length analysis  
- Results Display: Shows comprehensive analysis results in a scrollable text area  

## Requirements

- Java Development Kit (JDK) 8 or higher  
- Java Swing (included in standard JDK)  

## Installation

- Clone or download this repository  
- Ensure you have JDK installed on your system  
- Compile the Java file:
- javac SimpleNucleoscanTwoFrames.java

-
## How It Works

### Mismatch Detection

The program compares each nucleotide position between the reference and input sequences, counting positions where the nucleotides differ.

### Frame Shift Detection

Frame shifts are detected by checking if the sequence length is divisible by 3:

- No frame shift: Sequence length % 3 = 0  
- Frame shift detected: Sequence length % 3 ≠ 0  

This works because genetic codons are triplets of nucleotides, so a properly framed sequence should have a length divisible by 3.


## Architecture

The application uses a two-frame design pattern:

- Frame 1 (Selection Frame): File selection interface  
- Frame 2 (Results Frame): Analysis results display  

---

## Limitations

- Only compares sequences up to the length of the shorter sequence  
- Does not perform alignment or gap analysis  
- Frame shift detection is basic and assumes complete coding sequences  
- No support for ambiguous nucleotide codes  

---

## Future Enhancements

Potential improvements could include:

- ## Future Enhancements

Potential improvements and planned expansions include:

- Sequence alignment capabilities for more accurate comparison  
- Support for multiple sequence formats (GenBank, EMBL, etc.)  
- More sophisticated frame shift analysis beyond simple length checks  
- Export of analysis results to external files (CSV, TXT)  
- Support for analyzing multiple sample genomes alongside a reference genome  
- Genome-wide statistics including nucleotide composition and GC/AT percentages  
- Open Reading Frame (ORF) detection to identify potential coding regions  
- Codon usage analysis and frequency tables  
- Comparative mutation analysis across multiple genomes  
- GC skew visualization for genome composition analysis  
- Enhanced graphical user interface with tabbed analysis panels and tables  
- Visualization of mismatch and mutation positions along the genome  
- Codon-level and amino acid translation analysis  
- Improved performance for large genome sequences  



```bash
javac SimpleNucleoscanTwoFrames.java

## GenomeAnalysisApp

A Java Swing–based desktop application for comparative genome analysis and visualization.

Developed by Yogita Tiwari
M.Sc. Bioinformatics & Data Science

## Overview

GenomeAnalysisApp allows users to analyze a reference genome alongside one or more sample genomes using FASTA input.

The application performs statistical analysis, mutation detection, ORF identification, codon usage profiling, and GC skew visualization through a tabbed GUI interface.

This project evolved from an earlier version (SimpleNucleoscan) that performed mismatch counting and basic frame shift detection.

## Screenshots

### Input Window
<img width="1119" height="659" alt="image" src="https://github.com/user-attachments/assets/3e57cfe3-73f7-42b8-88a7-0e0b2d4f9300" />

### Results Dashboard
<img width="1346" height="582" alt="image" src="https://github.com/user-attachments/assets/6c2b1f0e-d1b0-49bd-a80b-9c7b65f9e8bd" />
<img width="1348" height="489" alt="image" src="https://github.com/user-attachments/assets/aa5b09c9-7e03-44de-ae2e-c989420c8f4c" />
<img width="1357" height="871" alt="image" src="https://github.com/user-attachments/assets/004c18a8-8ba4-4be6-a012-993352c3189a" />
<img width="1353" height="870" alt="image" src="https://github.com/user-attachments/assets/0129efbc-d81f-4631-b17f-6c6d25bbe4c8" />

### GC Skew Plot
<img width="1355" height="877" alt="image" src="https://github.com/user-attachments/assets/c88d3ea4-a09f-4a0f-8c19-a35d1390ab42" />


## Features

FASTA parsing (single reference + multiple samples)

Genome statistics (Length, A/T/G/C count, GC% and AT%)

Mutation detection (position-wise substitutions)

ORF detection (ATG → TAA/TAG/TGA)

Codon usage analysis

GC skew visualization using Graphics2D

Tabbed results dashboard

## How It Works

Enter reference genome in FASTA format.

Enter one or more sample genomes.

Click Analyze Genome.

View results across multiple tabs:

Genome Statistics

ORFs

Codon Usage

Mutations

GC Skew Plot

## How to Run

# Compile:

javac GenomeAnalysisApp.java


# Run:

java GenomeAnalysisApp

## Limitations

No sequence alignment (direct position comparison)

No insertion/deletion detection

Designed for small–medium genome sequences

## Future Improvements

Sequence alignment algorithms

Indel detection

Amino acid translation

CSV export

Adjustable GC skew window size

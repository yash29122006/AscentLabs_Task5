# Task 5 – Student Report Card Generator

## Description
A Java-based Student Report Card Generator that reads student details and marks from a text file, calculates percentages and grades, and generates a formatted report in a separate output file.

The program also provides class statistics, identifies the topper, and handles invalid student records and file-related errors.

## Features
- Reads multiple student records from students.txt.
- Calculates percentages automatically.
- Assigns grades based on percentage.
- Validates student names, marks, and maximum marks.
- Handles invalid formats and student data.
- Generates a formatted report in report.txt.
- Calculates class average.
- Displays total, passed, and failed students.
- Identifies the class topper.
- Generates a grade-wise student count.
- Handles file-related exceptions.

## Grade Criteria

| Percentage | Grade |
|---|---|
| 90% and above | A+ |
| 80% – 89% | A |
| 70% – 79% | B |
| 60% – 69% | C |
| 50% – 59% | D |
| Below 50% | F |

## Input Format
Student records are stored in students.txt.

Example:
Yash, 92, 100
Ayush, 85, 100
Aman, 76, 100

Format: Name, Obtained Marks, Maximum Marks

## Output
The program generates report.txt containing:
- Student-wise marks, percentages, and grades.
- Class summary and average percentage.
- Pass/fail statistics.
- Topper details.
- Grade-wise student count.
- Number of successfully processed records.

## Technologies Used
- Java
- File Handling (BufferedReader and BufferedWriter)
- Java NIO (Path and Files)
- ArrayList
- LinkedHashMap
- Exception Handling
- Input Validation

## What I Learned
- Reading and writing files in Java.
- Handling exceptions and invalid input.
- Working with collections such as ArrayList and LinkedHashMap.
- Processing multiple records efficiently.
- Generating structured reports.
- Applying validation to real-world data.

## How to Run
1. Create a file named students.txt.
2. Add student records using the specified input format.
3. Run Main.java.
4. Open the generated report.txt file to view the results.

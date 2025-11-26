import javax.swing.*;
import java.io.*;
import java.nio.file.*;
import java.util.List;



public class FileScan {
    public static void main(String[] args) {
        File fileToScan;

        if (args.length > 0) {
            fileToScan = new File(args[0]);
            if (!fileToScan.exists()) {
                System.out.println("Error... File not found " + args[0]);
                return;
            }
            System.out.println("Using file from command-line: " + args[0]);
        } else {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(null);

            if (result == JFileChooser.APPROVE_OPTION) {
                fileToScan = chooser.getSelectedFile();
                System.out.println("Using file from file choose: " + fileToScan);
            } else {
                System.out.println("File selection cancelled.");
                return;
            }
        }

        scanFile(fileToScan);
    }

        public static void scanFile(File selectedFile) {
            Path filePath = selectedFile.toPath();

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            System.out.println("\nReading file: " + selectedFile.getName());
            System.out.println("=========================================\n");

            try {
                List<String> lines = Files.readAllLines(filePath);

                for (String line : lines) {
                    System.out.println(line); // echo to screen
                    lineCount++;
                    String[] words = line.trim().split("\\s+");
                    if (!line.trim().isEmpty()) {
                        wordCount += words.length;
                    }
                    charCount += line.length();
                }

                System.out.println("\n== File Summary ==");
                System.out.println("File Name: " + selectedFile.getName());
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + charCount);

            } catch (IOException e) {
                System.out.println("Error reading file: " + e.getMessage());
            }
        }
    }
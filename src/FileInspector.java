import javax.swing.*;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;

public class FileInspector {

    public static void main(String[] args) {
        // Open JFileChooser
        JFileChooser chooser = new JFileChooser("src");
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            System.out.println("Reading file: " + file.getName());
            System.out.println("----------------------------");

            try (BufferedReader reader = Files.newBufferedReader(file.toPath())) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);  // echo the line
                    lineCount++;

                    // Count words
                    String[] words = line.trim().split("\\s+");
                    if (!line.isEmpty()) {
                        wordCount += words.length;
                    }

                    // Count characters
                    charCount += line.length();
                }
            } catch (IOException e) {
                System.out.println("Error reading the file: " + e.getMessage());
            }

            // Summary report
            System.out.println("\nSummary Report");
            System.out.println("----------------------------");
            System.out.println("File Name: " + file.getName());
            System.out.println("Number of Lines: " + lineCount);
            System.out.println("Number of Words: " + wordCount);
            System.out.println("Number of Characters: " + charCount);
        } else {
            System.out.println("No file selected. Exiting program.");
        }
    }
}

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class DataGenerator {
    public static void main(String[] args) {
        String filePath = "input.txt";
        int lineCount = 10000000; // Change this to 1,000,000 for a heavy test

        System.out.println("Generating " + lineCount + " lines...");

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (int i = 1; i <= lineCount; i++) {
                // Writing "Line # - [Some dummy text]"
                // This helps you track exactly which lines are processed.
                writer.write("Record ID " + i + " - This is a test line for the pipeline.");
                writer.newLine();
            }
            System.out.println("File 'input.txt' generated successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
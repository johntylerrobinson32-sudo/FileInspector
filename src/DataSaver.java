import java.io.*;
import java.util.ArrayList;

public class DataSaver {

    public static void main(String[] args) {
        ArrayList<String> records = new ArrayList<>();
        int idCounter = 1;

        boolean keepGoing = true;

        while (keepGoing) {
            System.out.println("Enter data for new record:");

            String firstName = SafeInput.getNonZeroLengthString("First Name: ");
            String lastName = SafeInput.getNonZeroLengthString("Last Name: ");
            String idNumber = String.format("%06d", idCounter++);
            String email = SafeInput.getNonZeroLengthString("Email: ");
            int yearOfBirth = SafeInput.getRangedInt("Year of Birth (e.g. 1978): ", 1900, 2025);

            // CSV format
            String record = firstName + "," + lastName + "," + idNumber + "," + email + "," + yearOfBirth;
            records.add(record);

            keepGoing = SafeInput.getYNConfirm("Do you want to enter another record? (Y/N): ");
        }

        // Get file name to save
        String fileName = SafeInput.getNonZeroLengthString("Enter file name to save (include .csv): ");
        File file = new File("src/" + fileName);

        try (PrintWriter writer = new PrintWriter(new FileWriter(file))) {
            for (String record : records) {
                writer.println(record);
            }
            System.out.println("Data saved successfully to " + file.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}




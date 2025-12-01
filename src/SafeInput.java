import java.util.Scanner;

public class SafeInput {
    private static Scanner scanner = new Scanner(System.in);

    // Get a string that is not empty
    public static String getNonZeroLengthString(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("Input cannot be empty. Try again.");
        }
    }

    // Get an integer within a specific range
    public static int getRangedInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int input = Integer.parseInt(scanner.nextLine().trim());
                if (input >= min && input <= max) {
                    return input;
                }
            } catch (NumberFormatException ignored) {}
            System.out.println("Enter a number between " + min + " and " + max);
        }
    }

    // Get a Yes/No confirmation
    public static boolean getYNConfirm(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim().toUpperCase();
            if (input.equals("Y")) return true;
            if (input.equals("N")) return false;
            System.out.println("Enter Y or N.");
        }
    }

    // Optional: Get a string that matches a regular expression
    public static String getRegExString(String prompt, String pattern) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            if (input.matches(pattern)) {
                return input;
            }
            System.out.println("Invalid input. Try again.");
        }
    }
}

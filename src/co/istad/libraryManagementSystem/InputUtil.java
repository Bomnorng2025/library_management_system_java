package co.istad.libraryManagementSystem;

import java.util.Scanner;
import java.util.regex.Pattern;

public class InputUtil {
    public static Scanner scanner = new Scanner(System.in);

    // Pattern to check for 9 or 10 digits
    private static final Pattern PHONE_PATTERN = Pattern.compile("^\\d{9,10}$");

    public static String getText(String label) {
        System.out.print(label);
        return scanner.nextLine();
    }

    // Optional text input (returns null if Enter is pressed)
    public static String getOptionalText(String label, String currentValue) {
        String displayValue = (currentValue == null || currentValue.isEmpty()) ? "N/A" : currentValue;
        System.out.printf("%s (Current: %s, Press Enter to skip): ", label, displayValue);
        String input = scanner.nextLine();
        return input.isEmpty() ? null : input;
    }

    // Optional integer input (returns null if Enter is pressed)
    public static Integer getOptionalInteger(String label, Integer currentValue) {
        do {
            try {
                String displayValue = currentValue != null ? currentValue.toString() : "N/A";
                System.out.printf("%s (Current: %s, Press Enter to skip): ", label, displayValue);
                String input = scanner.nextLine();
                if (input.isEmpty()) {
                    return null;
                }
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("-> Invalid number format. Please enter a valid integer or press Enter.");
            }
        } while (true);
    }

    // Handles validated phone number input
    public static String getValidatedPhone(String label) {
        do {
            String phone = getText(label).trim();
            if (PHONE_PATTERN.matcher(phone).matches()) {
                return phone;
            } else {
                System.out.println("-> Invalid phone number format. Must be 9 or 10 digits.");
            }
        } while (true);
    }

    // Handles optional validated phone number input for updates
    public static String getOptionalValidatedPhone(String label, String currentValue) {
        do {
            String displayValue = (currentValue == null || currentValue.isEmpty()) ? "N/A" : currentValue;
            System.out.printf("%s (Current: %s, Press Enter to skip): ", label, displayValue);
            String input = scanner.nextLine().trim();
            if (input.isEmpty()) {
                return null;
            }
            if (PHONE_PATTERN.matcher(input).matches()) {
                return input;
            } else {
                System.out.println("-> Invalid phone number format. Must be 9 or 10 digits or press Enter to skip.");
            }
        } while (true);
    }


    public static Integer getInteger(String label) {
        do {
            try {
                System.out.print(label);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("-> Invalid number format.");
            }
        } while (true);
    }
}
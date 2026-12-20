package Task1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Task 1. Enter the number of lockers, then their sizes on the next line.");
        System.out.println("Example:  6  and then  10 20 20 30 50 80   (type 'exit' to quit)");
        while (scanner.hasNextLine()) {
            String first = scanner.nextLine().trim();
            if (first.equalsIgnoreCase("exit")) {
                return;
            }
            if (!first.isEmpty()) {
                String second = scanner.hasNextLine() ? scanner.nextLine().trim() : "";
                System.out.println(createLockers(first, second));
            }
        }
    }

    static String createLockers(String countText, String sizesText) {
        try {
            int n = parseNumber(countText, "a locker count must be a number");
            String[] parts = sizesText.isEmpty() ? new String[0] : sizesText.split("\\s+");
            if (n < 1 || parts.length != n) {
                return "Error: expected " + n + " locker sizes";
            }
            Locker[] lockers = new Locker[n];
            for (int i = 0; i < n; i++) {
                lockers[i] = new Locker(i + 1, parseNumber(parts[i], "a locker size must be a number"));
            }
            String text = "";
            for (int i = 0; i < n; i++) {
                text += (i > 0 ? "\n" : "") + lockers[i].describe(false);
            }
            return text;
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    private static int parseNumber(String text, String message) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(message);
        }
    }
}

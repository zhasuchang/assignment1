package Task4;

import java.util.Scanner;

public class Main {
    private static final int[] DEFAULT_SIZES = {10, 20, 20, 30, 50, 80};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Task 4. Enter your barcode (6 digits), or 'exit' to quit.");
        while (scanner.hasNextLine()) {
            String code = scanner.nextLine().trim();
            if (code.equalsIgnoreCase("exit")) {
                return;
            }
            if (!code.isEmpty()) {
                runDay(code);
            }
        }
    }

    private static void runDay(String code) {
        if (!code.matches("[0-9]{6}")) {
            System.out.println("Error: a barcode must have exactly 6 digits");
            return;
        }
        LockerRoom room = newDefaultRoom();
        for (int i = 0; i < code.length(); i++) {
            int bag = (code.charAt(i) - '0' + 1) * 5;
            System.out.println(execute(room, "put S" + (i + 1) + " " + bag));
        }
        System.out.println(execute(room, "take S2"));
        System.out.println(execute(room, "take S5"));
        System.out.println(execute(room, "put S7 40"));
        System.out.println(execute(room, "put S8 15"));
        System.out.println(execute(room, "report"));
    }

    static String execute(LockerRoom room, String line) {
        String[] words = line.trim().split("\\s+");
        try {
            String command = words[0].toLowerCase();
            if (command.equals("put") && words.length == 3) {
                Student student = new Student(words[1], parseNumber(words[2], "a bag size must be a number"));
                Locker locker = room.put(student);
                return student.getName() + " -> locker " + locker.getNumber() + " (" + locker.getSize() + " l)";
            } else if (command.equals("take") && words.length == 2) {
                Locker locker = room.take(words[1]);
                return words[1] + " took the bag from locker " + locker.getNumber();
            } else if (command.equals("where") && words.length == 2) {
                return words[1] + ": locker " + room.where(words[1]).getNumber();
            } else if (command.equals("report") && words.length == 1) {
                return room.report();
            }
            return "Error: unknown command or wrong number of words";
        } catch (IllegalArgumentException | IllegalStateException e) {
            return "Error: " + e.getMessage();
        }
    }

    static LockerRoom newDefaultRoom() {
        LockerRoom room = new LockerRoom(DEFAULT_SIZES.length);
        for (int i = 0; i < DEFAULT_SIZES.length; i++) {
            room.addLocker(DEFAULT_SIZES[i]);
        }
        return room;
    }

    private static int parseNumber(String text, String message) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(message);
        }
    }
}

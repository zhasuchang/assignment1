package Task3;

import java.util.Scanner;

public class reportMain {
    private static final int[] DEFAULT_SIZES = {10, 20, 20, 30, 50, 80};

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LockerRoom room = newDefaultRoom();
        System.out.println("Task 3. Find and report.");
        System.out.println("Lockers: 10 20 20 30 50 80");
        System.out.println("Commands: put <name> <bag>, take <name>, where <name>, status, report, exit");
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) {
                return;
            }
            if (!line.isEmpty()) {
                System.out.println(execute(room, line));
            }
        }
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
            } else if (command.equals("status") && words.length == 1) {
                return room.describeAll(false);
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

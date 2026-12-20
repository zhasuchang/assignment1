import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        LockerRoom room = readRoom(scanner);
        if (room == null) {
            return;
        }

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                continue;
            }
            try {
                runCommand(room, line.split("\\s+"));
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static LockerRoom readRoom(Scanner scanner) {
        String capacityLine = nextNonEmptyLine(scanner);
        if (capacityLine == null) {
            System.out.println("Error: no input");
            return null;
        }
        LockerRoom room;
        try {
            room = new LockerRoom(Integer.parseInt(capacityLine));
        } catch (NumberFormatException e) {
            System.out.println("Error: the capacity must be a number");
            return null;
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
            return null;
        }

        String sizesLine = nextNonEmptyLine(scanner);
        if (sizesLine == null) {
            return room;
        }
        for (String word : sizesLine.split("\\s+")) {
            try {
                room.addLocker(Integer.parseInt(word));
            } catch (NumberFormatException e) {
                System.out.println("Error: a locker size must be a number");
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
        return room;
    }

    private static String nextNonEmptyLine(Scanner scanner) {
        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
        }
        return null;
    }

    private static void runCommand(LockerRoom room, String[] words) {
        String command = words[0];

        if (command.equals("put") && words.length == 3) {
            int bagSize;
            try {
                bagSize = Integer.parseInt(words[2]);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("a bag must be a number");
            }
            Student student = new Student(words[1], bagSize);
            Locker locker = room.put(student);
            System.out.println(student.getName() + " -> locker " + locker.getNumber()
                    + " (" + locker.getSize() + " l)");

        } else if (command.equals("take") && words.length == 2) {
            int number = room.take(words[1]);
            System.out.println(words[1] + " took the bag from locker " + number);

        } else if (command.equals("where") && words.length == 2) {
            Locker locker = room.findByName(words[1]);
            if (locker == null) {
                throw new IllegalStateException(words[1] + " has no locker");
            }
            System.out.println(words[1] + ": locker " + locker.getNumber());

        } else if (command.equals("status") && words.length == 1) {
            System.out.print(room.status());

        } else if (command.equals("report") && words.length == 1) {
            System.out.print(room.report());

        } else {
            throw new IllegalArgumentException("unknown command or wrong number of arguments: "
                    + String.join(" ", words));
        }
    }
}

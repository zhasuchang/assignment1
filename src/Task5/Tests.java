package Task5;

public class Tests {
    private static final String[][] CASES = {
        {"N", "", "put Aliya 15", "Aliya -> locker 2 (20 l)"},
        {"N", "put Aliya 15;put Dias 25;put Erlan 18", "where Dias", "Dias: locker 4"},
        {"N", "put Aliya 15", "take Aliya", "Aliya took the bag from locker 2"},
        {"N", "put Aliya 15;take Aliya", "put Dias 12", "Dias -> locker 2 (20 l)"},
        {"E", "", "put Aliya 20", "Aliya -> locker 2 (20 l)"},
        {"E", "", "put Dias 10", "Dias -> locker 1 (10 l)"},
        {"E", "", "put Erlan 100", "Error: no free locker for Erlan"},
        {"E", "put A 80;put B 50;put C 30;put D 20;put E 20;put F 10", "put G 1", "Error: no free locker for G"},
        {"W", "", "put Erlan 120", "Error: a bag must have 1-100 l"},
        {"W", "", "put Erlan 0", "Error: a bag must have 1-100 l"},
        {"W", "", "put Aliya abc", "Error: a bag size must be a number"},
        {"W", "put Aliya 15", "put Aliya 5", "Error: Aliya already has a locker"},
        {"W", "", "take Bob", "Error: Bob has no locker"},
        {"W", "", "where Bob", "Error: Bob has no locker"},
        {"W", "", "put Aliya", "Error: unknown command or wrong number of words"},
        {"W", "", "jump Aliya", "Error: unknown command or wrong number of words"},
    };

    public static void main(String[] args) {
        int passed = 0;
        for (int i = 0; i < CASES.length; i++) {
            String[] test = CASES[i];
            LockerRoom room = Main.newDefaultRoom();
            if (!test[1].isEmpty()) {
                for (String setup : test[1].split(";")) {
                    Main.execute(room, setup);
                }
            }
            String actual;
            try {
                actual = Main.execute(room, test[2]);
            } catch (RuntimeException e) {
                actual = "The program crashed";
            }
            boolean ok = test[3].equals(actual);
            if (ok) {
                passed++;
            }
            print(i + 1, test, actual, ok);
        }
        String expected = "Error: a locker size must be 1-100";
        String actual;
        try {
            new Locker(2, 0);
            actual = "no error";
        } catch (IllegalArgumentException e) {
            actual = "Error: " + e.getMessage();
        }
        boolean ok = expected.equals(actual);
        if (ok) {
            passed++;
        }
        print(CASES.length + 1, new String[] {"W", "", "new Locker(2, 0)", expected}, actual, ok);
        System.out.println("Passed " + passed + " of " + (CASES.length + 1));
    }

    private static void print(int number, String[] test, String actual, boolean ok) {
        System.out.println("#" + number + " [" + test[0] + "]");
        System.out.println("  Setup:    " + (test[1].isEmpty() ? "(none)" : test[1].replace(";", ", ")));
        System.out.println("  Input:    " + test[2]);
        System.out.println("  Expected: " + test[3]);
        System.out.println("  Actual:   " + actual);
        System.out.println("  Result:   " + (ok ? "PASS" : "FAIL"));
    }
}

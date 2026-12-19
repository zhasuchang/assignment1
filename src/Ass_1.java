import java.util.Scanner;

public class Ass_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        Locker[] lockers = new Locker[n];

        for (int i = 0; i < n; i++) {
            int size = sc.nextInt();
            if (size < 1 || size > 100) {
                System.out.println("Error: a locker size must be 1-100");
                return;
            }
            lockers[i] = new Locker(i + 1, size);
        }

        for (int i = 0; i < n; i++) {
            System.out.println("Locker " + lockers[i].getNumber() + " (" + lockers[i].getSize() + " l): free");
        }
    }
}
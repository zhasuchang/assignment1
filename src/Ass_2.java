public class LockerRoom {
    Locker[] lockers = {
            new Locker(1, 10),
            new Locker(2, 20),
            new Locker(3, 20),
            new Locker(4, 30),
            new Locker(5, 50),
            new Locker(6, 80)
    };

    public void put(String name, int size) {
        if (size < 1 || size > 100) {
            System.out.println("Error: a bag must have 1-100 l");
            return;
        }

        for (Locker l : lockers) {
            if (!l.isFree() && l.student.name.equals(name)) {
                System.out.println("Error: " + name + " already has a locker");
                return;
            }
        }

        for (Locker l : lockers) {
            if (l.isFree() && l.size >= size) {
                l.student = new Student(name, size);
                System.out.println(name + " -> locker " + l.number + " (" + l.size + " l)");
                return;
            }
        }

        System.out.println("Error: no free locker for " + name);
    }

    public void take(String name) {
        for (Locker l : lockers) {
            if (!l.isFree() && l.student.name.equals(name)) {
                l.student = null;
                System.out.println(name + " took the bag from locker " + l.number);
                return;
            }
        }
        System.out.println("Error: " + name + " has no locker");
    }

    public void status() {
        for (Locker l : lockers) {
            if (l.isFree()) {
                System.out.println("Locker " + l.number + " (" + l.size + " l): free");
            } else {
                System.out.println("Locker " + l.number + " (" + l.size + " l): " + l.student.name + ", bag " + l.student.bagSize + " l");
            }
        }
    }
}
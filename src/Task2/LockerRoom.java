package Task2;

public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("a locker count must be positive");
        }
        lockers = new Locker[capacity];
        count = 0;
    }

    public void addLocker(int size) {
        if (count == lockers.length) {
            throw new IllegalStateException("the locker room is full");
        }
        lockers[count] = new Locker(count + 1, size);
        count++;
    }

    public Locker put(Student student) {
        if (findByName(student.getName()) != null) {
            throw new IllegalStateException(student.getName() + " already has a locker");
        }
        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            boolean fits = current.isFree() && current.getSize() >= student.getBagSize();
            if (fits && (best == null || current.getSize() < best.getSize())) {
                best = current;
            }
        }
        if (best == null) {
            throw new IllegalStateException("no free locker for " + student.getName());
        }
        best.put(student);
        return best;
    }

    public Locker take(String name) {
        Locker locker = where(name);
        locker.take();
        return locker;
    }

    public Locker where(String name) {
        Locker locker = findByName(name);
        if (locker == null) {
            throw new IllegalStateException(name + " has no locker");
        }
        return locker;
    }

    private Locker findByName(String name) {
        for (int i = 0; i < count; i++) {
            Locker locker = lockers[i];
            if (!locker.isFree() && locker.getOwner().getName().equals(name)) {
                return locker;
            }
        }
        return null;
    }

    public String describeAll(boolean withEmpty) {
        String text = "";
        for (int i = 0; i < count; i++) {
            if (i > 0) {
                text += "\n";
            }
            text += lockers[i].describe(withEmpty);
        }
        return text;
    }

    public int getCount() {
        return count;
    }
}

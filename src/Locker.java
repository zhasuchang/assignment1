public class Locker {
    private int number;
    private int size;
    private boolean free;

    public Locker(int number, int size) {
        this.number = number;
        this.size = size;
        this.free = true;
    }

    public int getNumber() {
        return number;
    }

    public int getSize() {
        return size;
    }

    public boolean isFree() {
        return free;
    }
}
package lab22_24;


class SharedCounter {
    int count = 0;

    // Unsynchronized increment causes a race condition
    public void increment() {
        count++;
    }
}
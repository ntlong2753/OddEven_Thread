public class TestThread {
    public static void main(String[] args) {
        OddThread oddThread = new OddThread();
        EvenThread evenThread = new EvenThread();

        Thread odd = new Thread(oddThread);
        Thread even = new Thread(evenThread);

        odd.start();

        try {
            odd.join();

        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        even.start();
    }
}

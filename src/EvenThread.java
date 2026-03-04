public class EvenThread extends  Thread {
    @Override
    public void run() {
        try {
            System.out.println("Bắt đầu EvenThread...");
            for (int i = 1; i <= 10; i++) {
                if (i % 2 == 0) {
                    System.out.println("EvenThread: " + i);
                    Thread.sleep(10);
                }
            }
        } catch (InterruptedException e) {
            System.out.println("EvenThread bị ngắt quãng!");
        }
        System.out.println("Kết thúc EvenThread.");
    }
}

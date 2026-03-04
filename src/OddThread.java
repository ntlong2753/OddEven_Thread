public class OddThread extends  Thread{
    @Override
    public void run() {
        try {
            System.out.println("Bắt đầu OddThread...");
            for (int i = 1; i <= 10; i++) {
                if (i % 2 != 0) {
                    System.out.println("OddThread: " + i);
                    Thread.sleep(10);
                }
            }
        } catch (InterruptedException e) {
            System.out.println("OddThread bị ngắt quãng!");
        }
        System.out.println("Kết thúc OddThread.");
    }
}

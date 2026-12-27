package multithrading;

public class WaitMethod {

    private boolean available = false;

    public synchronized void consume()
            throws InterruptedException {

        while (!available) {
            System.out.println("Consumer is waiting...");
            wait();
        }

        System.out.println("Consumer received the item!");
        available = false;
    }

    public synchronized void produce() {

        System.out.println("Producer is producing item...");

        available = true;
        System.out.println("Producer notifying consumer...");
        notify();
    }

    static void main() {

        WaitMethod waitMethod = new WaitMethod();
        Thread thread1 = new Thread(() -> {
            try {
                waitMethod.consume();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        });

        Thread thread2 = new Thread(() -> {
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            waitMethod.produce();
        });

        thread1.start();
        thread2.start();
    }
}

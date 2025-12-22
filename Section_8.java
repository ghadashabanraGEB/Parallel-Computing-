import java.util.concurrent.Semaphore;
import java.util.concurrent.atomic.AtomicInteger;

public class Section_8 {

    private static Semaphore semaphore = new Semaphore(2);
    private static AtomicInteger atomicCounter = new AtomicInteger(0);
    private static volatile boolean running = true;

    static class Task implements Runnable {
        private int id;

        Task(int id) {
            this.id = id;
        }

        public void run() {
            try {
                semaphore.acquire();

                int value = atomicCounter.incrementAndGet();
                System.out.println("Thread " + id + " AtomicCounter = " + value);

                Thread.sleep(500);

                semaphore.release();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    public static void main(String[] args) {
        new Thread(new Task(1)).start();
        new Thread(new Task(2)).start();
        new Thread(new Task(3)).start();

        running = false;
        System.out.println("Running = " + running);
    }
}

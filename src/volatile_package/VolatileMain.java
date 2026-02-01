package volatile_package;

public class VolatileMain {

    public static void main(String[] args) {

        SharedFlag flag = new SharedFlag();

        Thread worker = new Thread(() -> {
            System.out.println("Worker started");
            while (flag.running) {
                // waiting
            }
            System.out.println("Worker stopped");
        });

        Thread stopper = new Thread(() -> {
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            flag.running = false;
            System.out.println("Flag updated by stopper thread");
        });

        worker.start();
        stopper.start();
    }
}

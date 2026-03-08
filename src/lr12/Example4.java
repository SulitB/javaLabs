package lr12;

public class Example4 {
    // Creates 10 threads and prints their numbers.
    public static void main(String[] args) {
        Thread[] threads = new Thread[10];

        for (int i = 0; i < threads.length; i++) {
            final int number = i + 1;
            threads[i] = new Thread(new Runnable() {
                @Override
                public void run() {
                    System.out.println("Thread number: " + number);
                }
            }, "Thread-" + number);
        }

        for (Thread thread : threads) {
            thread.start();
        }

        for (Thread thread : threads) {
            try {
                thread.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

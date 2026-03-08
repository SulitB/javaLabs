package lr12;

public class Example2 {
    // Prints numbers from 1 to 10 with a one-second pause.
    private static class NumberPrinter implements Runnable {
        @Override
        public void run() {
            for (int i = 1; i <= 10; i++) {
                System.out.println(i);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }

    // Starts one thread and waits for it to finish.
    public static void main(String[] args) {
        Thread thread = new Thread(new NumberPrinter(), "NumberPrinter");
        thread.start();

        try {
            thread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

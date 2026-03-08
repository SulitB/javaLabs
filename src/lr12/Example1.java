package lr12;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Example1 {
    // Prints current time once per second for about 10 seconds.
    private static class TimePrinter implements Runnable {
        private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

        @Override
        public void run() {
            for (int i = 0; i < 10; i++) {
                String time = LocalTime.now().format(FORMATTER);
                System.out.println(Thread.currentThread().getName() + " - " + time);
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    break;
                }
            }
        }
    }

    // Starts two threads and waits for them to finish.
    public static void main(String[] args) {
        Thread first = new Thread(new TimePrinter(), "Thread-1");
        Thread second = new Thread(new TimePrinter(), "Thread-2");

        first.start();
        second.start();

        try {
            first.join();
            second.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

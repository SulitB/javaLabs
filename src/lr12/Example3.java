package lr12;

public class Example3 {
    // Coordinates two threads so they print odd and even numbers in order.
    private static class NumberPrinter {
        private final int limit;
        private int current = 1;
        private boolean oddTurn = true;

        NumberPrinter(int limit) {
            this.limit = limit;
        }

        public synchronized void printOdd() {
            while (current <= limit) {
                while (!oddTurn && current <= limit) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                if (current > limit) {
                    notifyAll();
                    return;
                }
                System.out.println(Thread.currentThread().getName() + ": " + current);
                current++;
                oddTurn = false;
                notifyAll();
            }
        }

        public synchronized void printEven() {
            while (current <= limit) {
                while (oddTurn && current <= limit) {
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
                if (current > limit) {
                    notifyAll();
                    return;
                }
                System.out.println(Thread.currentThread().getName() + ": " + current);
                current++;
                oddTurn = true;
                notifyAll();
            }
        }
    }

    // Starts two threads that print odd and even numbers.
    public static void main(String[] args) {
        NumberPrinter printer = new NumberPrinter(10);

        Thread oddThread = new Thread(new Runnable() {
            @Override
            public void run() {
                printer.printOdd();
            }
        }, "OddThread");

        Thread evenThread = new Thread(new Runnable() {
            @Override
            public void run() {
                printer.printEven();
            }
        }, "EvenThread");

        oddThread.start();
        evenThread.start();

        try {
            oddThread.join();
            evenThread.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

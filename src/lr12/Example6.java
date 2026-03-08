package lr12;

import java.util.Random;

public class Example6 {
    // Sums the array values using multiple threads.
    public static long sum(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }

        int processors = Runtime.getRuntime().availableProcessors();
        int threadCount = Math.min(processors, array.length);

        long[] results = new long[threadCount];
        Thread[] threads = new Thread[threadCount];

        int baseSize = array.length / threadCount;
        int remainder = array.length % threadCount;

        int start = 0;
        for (int i = 0; i < threadCount; i++) {
            int size = baseSize + (i < remainder ? 1 : 0);
            int end = start + size;
            threads[i] = new SumWorker(array, start, end, results, i);
            start = end;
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

        long total = 0;
        for (long part : results) {
            total += part;
        }
        return total;
    }

    private static class SumWorker extends Thread {
        private final int[] array;
        private final int start;
        private final int end;
        private final long[] results;
        private final int index;

        SumWorker(int[] array, int start, int end, long[] results, int index) {
            this.array = array;
            this.start = start;
            this.end = end;
            this.results = results;
            this.index = index;
        }

        @Override
        public void run() {
            long localSum = 0;
            for (int i = start; i < end; i++) {
                localSum += array[i];
            }
            results[index] = localSum;
        }
    }

    // Creates a test array and prints the result.
    public static void main(String[] args) {
        int[] data = new int[20];
        Random random = new Random();
        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(100);
        }

        long sum = sum(data);
        System.out.println("Sum: " + sum);
    }
}

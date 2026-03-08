package lr12;

import java.util.Random;

public class Example5 {
    // Finds the maximum value in the array using multiple threads.
    public static int findMax(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array must not be empty");
        }

        int processors = Runtime.getRuntime().availableProcessors();
        int threadCount = Math.min(processors, array.length);

        int[] results = new int[threadCount];
        Thread[] threads = new Thread[threadCount];

        int baseSize = array.length / threadCount;
        int remainder = array.length % threadCount;

        int start = 0;
        for (int i = 0; i < threadCount; i++) {
            int size = baseSize + (i < remainder ? 1 : 0);
            int end = start + size;
            threads[i] = new MaxWorker(array, start, end, results, i);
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

        int max = results[0];
        for (int i = 1; i < results.length; i++) {
            if (results[i] > max) {
                max = results[i];
            }
        }
        return max;
    }

    private static class MaxWorker extends Thread {
        private final int[] array;
        private final int start;
        private final int end;
        private final int[] results;
        private final int index;

        MaxWorker(int[] array, int start, int end, int[] results, int index) {
            this.array = array;
            this.start = start;
            this.end = end;
            this.results = results;
            this.index = index;
        }

        @Override
        public void run() {
            int localMax = array[start];
            for (int i = start + 1; i < end; i++) {
                if (array[i] > localMax) {
                    localMax = array[i];
                }
            }
            results[index] = localMax;
        }
    }

    // Creates a test array and prints the result.
    public static void main(String[] args) {
        int[] data = new int[20];
        Random random = new Random();
        for (int i = 0; i < data.length; i++) {
            data[i] = random.nextInt(100);
        }

        int max = findMax(data);
        System.out.println("Max value: " + max);
    }
}

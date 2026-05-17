package lb12;

import java.util.Arrays;

public class Task06 {
    public static void main(String[] args) throws InterruptedException {
        int[] numbers = {18, 4, 91, 17, 35, 73, 12, 64, 29, 100, 8, 56};

        long sum = sumParallel(numbers);
        System.out.println("Массив: " + Arrays.toString(numbers));
        System.out.println("Сумма элементов: " + sum);
    }

    public static long sumParallel(int[] numbers) throws InterruptedException {
        int threadCount = Runtime.getRuntime().availableProcessors(); // Создаем столько потоков, сколько ядер у процессора
        Thread[] threads = new Thread[threadCount];
        long[] partialSums = new long[threadCount]; // Каждый поток запишет сюда сумму своего участка

        for (int i = 0; i < threadCount; i++) {
            int threadIndex = i;
            int start = threadIndex * numbers.length / threadCount; // Начальный индекс участка массива
            int end = (threadIndex + 1) * numbers.length / threadCount; // Конечный индекс участка массива

            threads[i] = new Thread(() -> {
                long localSum = 0;
                for (int j = start; j < end; j++) {
                    localSum += numbers[j]; // Складываем элементы только в пределах участка текущего потока
                }
                partialSums[threadIndex] = localSum; // Сохраняем частичную сумму для главного потока.
            });
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join(); // Дожидаемся, пока все потоки закончат вычисления
        }

        long totalSum = 0;
        for (long partialSum : partialSums) {
            totalSum += partialSum; // Складываем результаты всех потоков
        }

        return totalSum;
    }
}

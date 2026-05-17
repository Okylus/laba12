package lb12;

import java.util.Arrays;

public class Task05 {
    public static void main(String[] args) throws InterruptedException {
        int[] numbers = {18, 4, 91, 17, 35, 73, 12, 64, 29, 100, 8, 56};

        int max = findMaxParallel(numbers);
        System.out.println("Массив: " + Arrays.toString(numbers));
        System.out.println("Максимальный элемент: " + max);
    }

    public static int findMaxParallel(int[] numbers) throws InterruptedException {
        if (numbers.length == 0) {
            throw new IllegalArgumentException("Массив не должен быть пустым");
        }

        int threadCount = Runtime.getRuntime().availableProcessors(); // Количество потоков равно числу ядер процессора
        Thread[] threads = new Thread[threadCount];
        int[] partialMaxValues = new int[threadCount]; // Здесь каждый поток сохранит максимум своего участка
        Arrays.fill(partialMaxValues, Integer.MIN_VALUE);

        for (int i = 0; i < threadCount; i++) {
            int threadIndex = i;
            int start = threadIndex * numbers.length / threadCount; // Начало участка для текущего потока
            int end = (threadIndex + 1) * numbers.length / threadCount; // Конец участка, не включая этот индекс

            threads[i] = new Thread(() -> {
                int localMax = Integer.MIN_VALUE;
                for (int j = start; j < end; j++) {
                    localMax = Math.max(localMax, numbers[j]); // Находим максимум только в своем участке массива
                }
                partialMaxValues[threadIndex] = localMax; // Записываем локальный максимум в общую таблицу результатов.
            });
            threads[i].start();
        }

        for (Thread thread : threads) {
            thread.join(); // После join результаты потока уже доступны главному потоку
        }

        int max = partialMaxValues[0];
        for (int value : partialMaxValues) {
            max = Math.max(max, value); // Объединяем частичные максимумы в один итоговый максимум
        }

        return max;
    }
}

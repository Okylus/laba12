package lb12;

public class Task03 {
    public static void main(String[] args) throws InterruptedException {
        Thread evenThread = new Thread(() -> printNumbersByRemainder(0), "Четный поток");
        Thread oddThread = new Thread(() -> printNumbersByRemainder(1), "Нечетный поток");

        evenThread.start(); // Запускаем поток для четных чисел.
        oddThread.start(); // Запускаем поток для нечетных чисел.

        evenThread.join(); // Ждем завершения потока с четными числами.
        oddThread.join(); // Ждем завершения потока с нечетными числами.
    }

    private static void printNumbersByRemainder(int remainder) {
        for (int number = 1; number <= 10; number++) {
            if (number % 2 == remainder) { // Проверяем, подходит ли число потоку: четное или нечетное.
                System.out.println(Thread.currentThread().getName() + ": " + number);
            }
        }
    }
}

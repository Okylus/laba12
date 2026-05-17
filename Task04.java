package lb12;

public class Task04 {
    public static void main(String[] args) throws InterruptedException {
        Thread[] threads = new Thread[10]; // Массив нужен, чтобы сохранить ссылки на все созданные потоки

        for (int i = 0; i < threads.length; i++) {
            int threadNumber = i + 1; // Сохраняем номер в отдельную переменную для использования внутри lambda
            threads[i] = new Thread(() -> System.out.println("Номер потока: " + threadNumber));
            threads[i].start(); // Запускаем поток сразу после создания
        }

        for (Thread thread : threads) {
            thread.join(); // Ждем завершения каждого потока перед окончанием программы
        }
    }
}

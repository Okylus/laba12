package lb12;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Task01 {
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static void main(String[] args) throws InterruptedException {
        Runnable printTimeTask = () -> {
            long endTime = System.currentTimeMillis() + 10_000; // Задаем время окончания работы потока: через 10 секунд

            while (System.currentTimeMillis() < endTime) {
                String threadName = Thread.currentThread().getName(); // Получаем имя текущего потока.
                String currentTime = LocalTime.now().format(TIME_FORMAT); // Форматируем текущее время для вывода
                System.out.println(threadName + ": " + currentTime);

                try {
                    Thread.sleep(1000); // Делаем паузу, чтобы время выводилось один раз в секунду
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); // Возвращаем потоку флаг прерывания
                    break;
                }
            }
        };

        Thread firstThread = new Thread(printTimeTask, "Первый поток");
        Thread secondThread = new Thread(printTimeTask, "Второй поток");

        firstThread.start(); // Запускаем первый поток
        secondThread.start(); // Запускаем второй поток

        firstThread.join(); // Ждем завершения первого потока
        secondThread.join(); // Ждем завершения второго потока
    }
}

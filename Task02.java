package lb12;

public class Task02 {
    public static void main(String[] args) throws InterruptedException {
        Thread numberThread = new Thread(() -> {
            for (int number = 1; number <= 10; number++) {
                System.out.println(number); // Выводим очередное число на экран

                try {
                    Thread.sleep(1000); // Приостанавливаем поток на 1 секунду между выводами
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt(); // Сохраняем информацию о прерывании потока
                    break;
                }
            }
        }, "Поток чисел");

        numberThread.start(); // Запускаем поток для вывода чисел
        numberThread.join(); // Ждем, пока поток выведет все числа
    }
}

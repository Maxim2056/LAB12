package L128;

import java.util.Scanner;

public class ThrowsDemo {
    public void getKey() {
        Scanner myScanner = new Scanner(System.in);

        while (true) { // Запускаем бесконечный цикл
            System.out.print("Enter a key: ");
            String key = myScanner.next(); // Получаем ввод от пользователя
            try {
                printDetails(key); // Обрабатываем ввод в блоке try
                break; // Если все прошло успешно, выходим из цикла
            } catch (Exception e) {
                System.out.println("Caught an exception: " + e.getMessage());
                System.out.println("Please try again."); // Информируем пользователя о необходимости повторного ввода
            }
        }

        myScanner.close(); // Закрываем сканер
    }

    public void printDetails(String key) throws Exception {
        String message = getDetails(key); // Вызываем getDetails, который может выбрасывать исключение
        System.out.println(message);
    }

    private String getDetails(String key) throws Exception {
        if (key.equals("")) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }
}


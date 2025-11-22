package L127.b;

import java.util.Scanner;

public class ThrowsDemo {
    // Метод, который будет вызываться для получения ключа
    public void getKey() {
        Scanner myScanner = new Scanner(System.in);
        String key = myScanner.next(); // Получаем ввод от пользователя
        try {
            printDetails(key); // Обрабатываем ввод в блоке try
        } catch (Exception e) {
            System.out.println("Caught an exception: " + e.getMessage());
        }
    }

    // Метод, который может выбрасывать исключение
    public void printDetails(String key) throws Exception {
        String message = getDetails(key); // Вызываем getDetails, который может выбрасывать исключение
        System.out.println(message);
    }

    // Метод, который выбрасывает исключение, если ключ пуст
    private String getDetails(String key) throws Exception {
        if (key.equals("")) {
            throw new Exception("Key set to empty string");
        }
        return "data for " + key;
    }
}



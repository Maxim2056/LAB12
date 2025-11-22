package L127.a;

import java.util.Scanner;

public class ThrowsDemo {
    // Метод, который выбрасывает исключение
    public void getKey() throws Exception {
        Scanner myScanner = new Scanner(System.in);
        String key = myScanner.next();
        printDetails(key);
    }

    // Метод, который тоже может выбрасывать исключение
    public void printDetails(String key) throws Exception {
        String message = getDetails(key);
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



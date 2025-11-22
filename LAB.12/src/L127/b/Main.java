package L127.b;

public class Main {
    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();

        // Вызов метода getKey
        try {
            demo.getKey(); // Вводим строку с клавиатуры
        } catch (Exception e) {
            System.out.println("Caught an exception in main: " + e.getMessage());
        }
    }
}


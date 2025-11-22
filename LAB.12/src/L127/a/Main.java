package L127.a;

public class Main {
    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();

        // Вызов метода getKey и обработка возможных исключений
        try {
            demo.getKey(); // Вводим строку с клавиатуры
        } catch (Exception e) {
            System.out.println("Caught an exception in main: " + e.getMessage());
        }
    }
}



package L125.a;

public class Main {
    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();
        // Вызываем метод getDetails с null
        try {
            demo.getDetails(null);
        } catch (NullPointerException e) {
            System.out.println("Caught an exception: " + e.getMessage());
        }
    }
}


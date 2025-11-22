package L121.a;

public class Exception1 {
    public void exceptionDemo() {
        try {
            System.out.println(2 / 0); // Это вызовет исключение
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero: " + e.getMessage());
        }
    }
}



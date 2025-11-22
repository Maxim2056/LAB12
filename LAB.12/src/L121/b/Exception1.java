package L121.b;

public class Exception1 {
    public void exceptionDemo() {
        try {
            System.out.println(2.0 / 0.0); // Деление на ноль с плавающей точкой
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero: " + e.getMessage());
        }
    }
}


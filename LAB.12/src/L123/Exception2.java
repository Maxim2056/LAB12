package L123;

import java.util.Scanner;

public class Exception2 {
    public void exceptionDemo() {
        Scanner myScanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        String intString = myScanner.next();

        try {
            int i = Integer.parseInt(intString);
            System.out.println(2 / i);
        } catch (NumberFormatException e) {
            System.out.println("Invalid input: Not an integer.");
        } catch (ArithmeticException e) {
            System.out.println("Attempted division by zero.");
        } catch (Exception e) { // Общий блок catch
            System.out.println("An unexpected error occurred: " + e.getMessage());
        } finally {
            myScanner.close(); // Закрываем сканер
        }
    }
}


package L126.a;

public class Main {
    public static void main(String[] args) {
        ThrowsDemo demo = new ThrowsDemo();

        // Запустите с правильным значением для ключа
        demo.printMessage("ValidKey"); // Ожидаемый вывод: "data for ValidKey"

        // Запустите с null значением
        demo.printMessage(null); // Выводит сообщение об исключении
    }
}



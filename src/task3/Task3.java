package task3;

import java.util.function.Consumer;

public class Task3 {
    public static void main(String[] args) {
        Consumer<String> consumer = s -> System.out.println(" Salam " + s + " Bu gun necesen ?");

        consumer.accept("Elvin");



    }
}

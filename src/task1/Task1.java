package task1;

import java.nio.charset.IllegalCharsetNameException;
import java.util.function.Predicate;

public class Task1 {
    public static void main(String[] args) {
        Predicate<Integer> predicate = integer -> integer < 200 && 50 < integer;
        System.out.println(predicate.test(90));


    }


}

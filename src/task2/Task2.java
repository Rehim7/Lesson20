package task2;

import java.util.function.Function;

public class Task2 {
    public static void main(String[] args) {
        Function<Double, String> function = new Function<Double, String>() {
            @Override
            public String apply(Double aDouble) {
                return aDouble + " AZN";
            }
        };

        String apply = function.apply(98.90);
        System.out.println(apply);





    }
}

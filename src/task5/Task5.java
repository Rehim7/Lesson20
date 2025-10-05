package task5;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Task5 {
    public static void main(String[] args) {

        List<String> adlar = List.of("Ayan", "Samir", "Leyla", "Nigar", "Tural" , "Eli");
       Predicate<String> predicate = name -> name.length()>4 && name.endsWith("a");
        System.out.println(filterle(adlar, predicate));


    }

    public static List<String> filterle(List<String> siyahı, Predicate<String> şərt) {
        List<String> list = new ArrayList<>();
        for (String s : siyahı){
            if(şərt.test(s)){
                list.add(s);
            }
        }

        return list;
    }
}

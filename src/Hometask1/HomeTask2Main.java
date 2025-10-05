package Hometask1;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class HomeTask2Main {

    public static void main(String[] args) {

        Map<String, StringTransformer> textActions = new HashMap<>();
        textActions.put("upper", String::toUpperCase);
        textActions.put("lower", String::toLowerCase);
        textActions.put("reverse", s -> new StringBuilder(s).reverse().toString());
        textActions.put("trim", String::trim);

        Scanner sc = new Scanner(System.in);
        System.out.println("Icra etmek istedyiniz emeliyyati qeyd edin (upper,lower,reverse,trim)");
        String emeliyyat = sc.nextLine();
        System.out.println("Metno daxil edin");
        String metn = sc.nextLine();

        if (textActions.containsKey(emeliyyat)){
            StringTransformer stringTransformer = textActions.get(emeliyyat);
            String netice = stringTransformer.transform(metn);
            System.out.println("--- Nəticə ---");
            System.out.println("Əməliyyat: " + emeliyyat);
            System.out.println("Orijinal mətn: '" + metn + "'");
            System.out.println("Emal edilmiş mətn: '" + netice + "'");
        } else {
            System.out.println("Belə bir əmr mövcud deyil: " + emeliyyat);
        }

        sc.close();

    }
}

package task6;

public class task6Main {
    public static void main(String[] args) {
//        StringBuilder sb = new StringBuilder("Ders maraqlidir");
//        StringBuilder cumle = sb.reverse();
        Formatter formatter = setr -> new StringBuilder(setr).reverse().toString();
        System.out.println(formatter.setirler("Ders uzundur"));
    }
}
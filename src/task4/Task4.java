package task4;

public class Task4 implements Hesablama{
    public static void main(String[] args) {
        Hesablama hesablama = (a, b) -> a * b;
        Hesablama hesablama2 = (a, b) -> a - b;

        System.out.println(hesablama.hesablama(7, 9));
        System.out.println(hesablama2.hesablama(7, 9));
    }

    @Override
    public int hesablama(int a, int b) {
        return a - b;
    }

}

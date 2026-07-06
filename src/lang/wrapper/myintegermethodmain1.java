package lang.wrapper;

public class myintegermethodmain1 {
    public static void main(String[] args) {
        Myinteger myinteger = new Myinteger(10);
        int i1 = myinteger.compareto(5);
        int i2 = myinteger.compareto(10);
        int i3 = myinteger.compareto(20);

        System.out.println("i1 = " + i1);
        System.out.println("i2 = " + i2);
        System.out.println("i3 = " + i3);
    }
}

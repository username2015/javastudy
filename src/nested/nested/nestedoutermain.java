package nested.nested;

public class nestedoutermain {
    public static void main(String[] args) {
        //nestedoutermain outer = new nestedoutermain();
        nestedouter.nested nested = new nestedouter.nested();
        nested.print();

        System.out.println("nestedclass = " + nested.getClass());


    }
}

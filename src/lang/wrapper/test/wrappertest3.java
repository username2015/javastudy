package lang.wrapper.test;

public class wrappertest3 {
    public static void main(String[] args) {
        String str = "100";
        //String -> Integer
        Integer integer1 = Integer.valueOf(str);
        System.out.println("integer1 = " + integer1);

        //Integer -> int
        int intvalue = integer1.intValue();
        System.out.println("intvalue = " + intvalue);

        //int -> Interger
        Integer integer2 = Integer.valueOf(intvalue);
        System.out.println("interger2 = " + integer2);
    }
}

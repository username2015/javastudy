package lang.wrapper;

public class autoboxingmain1 {
    public static void main(String[] args) {
        //primitive -> wrapper
        int value = 7;
        Integer boxedvalue = Integer.valueOf(value);

        //wrapper -> primitive
        int unboxedvalue = boxedvalue.intValue();
        System.out.println("boxedvalue = " + boxedvalue);
        System.out.println("unboxedvalue = " + unboxedvalue);
    }
}

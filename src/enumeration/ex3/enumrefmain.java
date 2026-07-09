package enumeration.ex3;

public class enumrefmain {
    public static void main(String[] args) {
        System.out.println("class basic = " + grade.basic.getClass());
        System.out.println("class gold = " + grade.gold.getClass());
        System.out.println("class diamond = " + grade.diamond.getClass());

        System.out.println("ref basic = " + refvalue(grade.basic));
        System.out.println("ref gold = " + refvalue(grade.gold));
        System.out.println("ref diamond = " + refvalue(grade.diamond));

    }
    private static String refvalue(Object grade){
        return Integer.toHexString(System.identityHashCode(grade));
    }
}

package enumeration.ex2;

public class classrefmain {
    public static void main(String[] args) {
        System.out.println("class basic = " + classgrade.basic.getClass());
        System.out.println("class gold = " + classgrade.gold.getClass());
        System.out.println("class diamond = " + classgrade.diamond.getClass());

        System.out.println("ref basic = " + classgrade.basic);
        System.out.println("ref gold = " + classgrade.gold);
        System.out.println("ref diamond = " + classgrade.diamond);
    }
}

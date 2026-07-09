package enumeration.ref3;

public class enumrefmain3_3 {
    public static void main(String[] args) {
        int price = 10000;
        printdiscount(grade.basic,price);
        printdiscount(grade.gold,price);
        printdiscount(grade.diamond,price);
    }
    private static  void  printdiscount(grade grade, int price){
        System.out.println(grade.name() + "등급의 할인 금액: " + grade.discount(price));
    }
}

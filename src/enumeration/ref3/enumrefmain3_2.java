package enumeration.ref3;

public class enumrefmain3_2 {
    public static void main(String[] args) {
        int price = 10000;
        System.out.println("basic 등급의 할인 금액: " + grade.basic.discount(price));
        System.out.println("gold 등급의 할인 금액: " + grade.gold.discount(price));
        System.out.println("diamond 등급의 할인 금액: " + grade.diamond.discount(price));

    }
}

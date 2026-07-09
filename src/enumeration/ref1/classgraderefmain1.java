package enumeration.ref1;


public class classgraderefmain1 {
    public static void main(String[] args) {
        int price = 10000;
        discountservice discountservice = new discountservice();
        int basic = discountservice.discount(classgrade.basic,price);
        int gold = discountservice.discount(classgrade.gold,price);
        int diamond = discountservice.discount(classgrade.diamond,price);

        System.out.println("basic 등급의 할인 금액: " + basic);
        System.out.println("gold 등급의 할인 금액: " + gold);
        System.out.println("diamond 등급의 할인 금액: " + diamond);

    }
}

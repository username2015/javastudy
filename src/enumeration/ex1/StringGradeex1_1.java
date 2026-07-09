package enumeration.ex1;


public class StringGradeex1_1 {
    public static void main(String[] args) {
        int price = 10000;
        //Stringgrade 사용하라고 주석을 달아야 한다 다른 개발자들도 사용해야하지만 주석을 못 볼 가능성도 있다
        discountservice discountservice = new discountservice();
        int basic = discountservice.discount(Stringgrade.BASIC,price);
        int gold  =discountservice.discount(Stringgrade.GOLD,price);
        int diamond = discountservice.discount(Stringgrade.DIAMOND,price);

        System.out.println("basic 등급의 할인 금액: " + basic);
        System.out.println("gold 등급의 할인 금액: " + gold);
        System.out.println("diamond 등급의 할인 금액: " + diamond);
    }
}

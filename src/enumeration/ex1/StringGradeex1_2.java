package enumeration.ex1;


public class StringGradeex1_2 {
    public static void main(String[] args) {
        int price = 10000;
        discountservice discountservice = new discountservice();
        //존재하지 않는 등급
        int vip = discountservice.discount("vip",price);
        System.out.println("vip등급의 할인 금액: " + vip);
        //오타
        int diamondd = discountservice.discount("diamondd",price);
        System.out.println("diamondd등급의 할인 금액: " + diamondd);
        //대문자 입력
        int GOLD = discountservice.discount("GOLD",price);
        System.out.println("diamondd등급의 할인 금액: " + GOLD);

//        int basic = discountservice.discount("basic",price);
//        int gold  =discountservice.discount("gold",price);
//        int diamond = discountservice.discount("diamond",price);
//
//        System.out.println("basic 등급의 할인 금액: " + basic);
//        System.out.println("gold 등급의 할인 금액: " + gold);
//        System.out.println("diamond 등급의 할인 금액: " + diamond);
    }
}

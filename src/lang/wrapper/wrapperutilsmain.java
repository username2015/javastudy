package lang.wrapper;

public class wrapperutilsmain {
    public static void main(String[] args) {
        Integer i1 = Integer.valueOf(10);
        Integer.valueOf("10");
        int intvalue = Integer.parseInt("10");
 //parseint는 기본형으로 반환 valueof는 래퍼 타입으로 반환
        int compareresult = i1.compareTo(20);
        System.out.println("compareresult = " + compareresult);

        System.out.println("sum: " + Integer.sum(10,20));
        System.out.println("min: " + Integer.min(10,20));
        System.out.println("max: " + Integer.max(10,20));
    }
}

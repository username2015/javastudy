package enumeration.ref3;

public class enumrefmain3_4 {
    public static void main(String[] args) {
        int price = 10000;
        grade[] grades = grade.values();
        for (grade grade : grades) {
            printdiscount(grade,price);
        }
    }
    private static  void  printdiscount(grade grade, int price){
        System.out.println(grade.name() + "등급의 할인 금액: " + grade.discount(price));
    }
}

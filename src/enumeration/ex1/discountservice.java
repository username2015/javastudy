package enumeration.ex1;

public class discountservice {
    public int discount(String grade, int price){
        int discountpercent =0;
        if(grade.equals(Stringgrade.BASIC)){
            discountpercent = 10;
        } else if (grade.equals(Stringgrade.GOLD)) {
            discountpercent=20;
        }else if(grade.equals(Stringgrade.DIAMOND)){
            discountpercent=30;
        }else {
            System.out.println(grade + ": 할인x");
        }
        return price *discountpercent/100;
    }
}

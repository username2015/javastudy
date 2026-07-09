package enumeration.ex0;

public class discountservice {
    public int discount(String grade, int price){
        int discountpercent =0;
        if(grade.equals("basic")){
            discountpercent = 10;
        } else if (grade.equals("gold")) {
            discountpercent=20;
        }else if(grade.equals("diamond")){
            discountpercent=30;
        }else {
            System.out.println(grade + ": 할인x");
        }
        return price *discountpercent/100;
    }
}

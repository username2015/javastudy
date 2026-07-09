package enumeration.ex2;

import enumeration.ex1.Stringgrade;

public class discountservice {
    public int discount(classgrade classgrade, int price){
        int discountpercent =0;

        if(classgrade == classgrade.basic){
            discountpercent = 10;
        } else if (classgrade ==classgrade.gold) {
            discountpercent =20;
        } else if (classgrade == classgrade.gold) {
            discountpercent = 30;
        }else{
            System.out.println("할인 x");
        }
        return price *discountpercent/100;
    }
}

package enumeration.ref2;



public class discountservice {
    public int discount(grade grade, int price){
        return price *grade.getDiscountpercent()/100;
    }
}


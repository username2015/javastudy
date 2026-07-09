package enumeration.ref1;


public class discountservice {
    public int discount(classgrade classgrade, int price){
        return price * classgrade.getDiscountpercent() /100;
    }
}

package enumeration.ref1;
public class classgrade {
    public static final  classgrade basic = new classgrade(10); // x001
    public static final  classgrade gold = new classgrade(20); //x002
    public static final  classgrade diamond = new classgrade(30); // x003

    private final  int discountpercent;

    //private 생성자 추가
    public classgrade(int discountpercent) {
        this.discountpercent = discountpercent;
    }

    public int getDiscountpercent() {
        return discountpercent;
    }
}

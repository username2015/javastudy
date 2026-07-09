package enumeration.ref2;

public enum grade {
    basic(10),gold(20),diamond(30);

    private final int discountpercent;

    grade(int discountpercent) {
        this.discountpercent = discountpercent;
    }

    public int getDiscountpercent() {
        return discountpercent;
    }


}

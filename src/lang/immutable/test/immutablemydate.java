package lang.immutable.test;

public class immutablemydate {
    private final int year;
    private final int month;
    private final int day;

    public immutablemydate(int year, int month, int day) {
        this.year = year;
        this.month = month;
        this.day = day;
    }

    public immutablemydate withYear(int newyear) {
        return  new immutablemydate(newyear, month, day);
    }

    public immutablemydate withMonth(int newmonth) {
        return  new immutablemydate(year, newmonth, day);
    }

    public immutablemydate withDay(int newday) {
        return  new immutablemydate(year, month, newday);
    }
    @Override
    public String toString(){
        return year + "-" + month + "-" + day;
    }
}

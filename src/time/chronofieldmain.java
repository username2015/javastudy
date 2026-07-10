package time;

import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;

public class chronofieldmain {
    public static void main(String[] args) {
        ChronoField[] values = ChronoField.values();
        for (ChronoField value : values) {
            System.out.println(value + ", range = " + value.range());
        }
        System.out.println("month_of_year.range() = " + ChronoField.MONTH_OF_YEAR.range());
        System.out.println("day_of_month.range() = " + ChronoField.DAY_OF_MONTH.range());

    }
}

package time.test;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class testloopplus {
    public static void main(String[] args) {
        LocalDate startdate = LocalDate.of(2024,1,1);
        for (int i = 0; i < 5; i++) {
            LocalDate nextdate =startdate.plus(2*i, ChronoUnit.WEEKS);
            System.out.println("날짜 " + (i +1) + ": " + nextdate);
        }
    }
}

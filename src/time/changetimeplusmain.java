package time;

import java.time.LocalDateTime;
import java.time.Period;
import java.time.temporal.ChronoUnit;

public class changetimeplusmain {
    public static void main(String[] args) {
        LocalDateTime dt = LocalDateTime.of(2018,1,1,13,30,59);
        System.out.println("dt = " + dt );

        LocalDateTime plusdt1 = dt.plus(10, ChronoUnit.YEARS);
        System.out.println("plusdt1 = " + plusdt1);

        LocalDateTime plusdt2 = dt.plusYears(10);
        System.out.println("plusdt2 = " + plusdt2);

        Period period = Period.ofYears(10);
        LocalDateTime plusdt3 = dt.plus(period);
        System.out.println("plusdt3 = " + plusdt3);



    }
}

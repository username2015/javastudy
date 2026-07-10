package time.test;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.ZoneId;
import java.time.ZonedDateTime;

public class testzone {
    public static void main(String[] args) {
        ZonedDateTime seoultime =ZonedDateTime.of(LocalDate.of(2024,1,1), LocalTime.of(9,0), ZoneId.of("Asia/Seoul"));
        ZonedDateTime londontime = seoultime.withZoneSameInstant(ZoneId.of("Europe/London"));
        ZonedDateTime nytime = seoultime.withZoneSameInstant(ZoneId.of("America/New_York"));

        System.out.println("서울의 회의 시간: " + seoultime);
        System.out.println("런던의 회의 시간: " + londontime);
        System.out.println("뉴욕의 회의 시간: " + nytime);
    }
}

package time;

import java.time.LocalTime;

public class localtimemain {
    public static void main(String[] args) {
        LocalTime nowtime = LocalTime.now();
        LocalTime oftime = LocalTime.of(9,10,30);
        System.out.println("현재 시간 = " + nowtime);
        System.out.println("지정 시간 = " + oftime);

        //계산(불변)
        LocalTime oftimeplus = oftime.plusSeconds(30);
        System.out.println("지정 시간+30s = " + oftimeplus);
    }
}

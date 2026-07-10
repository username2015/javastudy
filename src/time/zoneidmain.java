package time;

import java.time.ZoneId;
import java.util.Set;

public class zoneidmain {
    public static void main(String[] args) {
        for (String avilablezoneid : ZoneId.getAvailableZoneIds()){
            ZoneId zoneId =ZoneId.of(avilablezoneid);
            System.out.println(zoneId  + " | " + zoneId.getRules());
        }
        ZoneId zoneId = ZoneId.systemDefault();
        System.out.println("ZoneId.systemDefault = " + zoneId);

        ZoneId seoulzoneid = ZoneId.of("Asia/Seoul");
        System.out.println("seoulzoneid = " + seoulzoneid);
    }
}

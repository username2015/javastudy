package time;

import java.time.LocalDate;

public class localdatemain {
    public static void main(String[] args) {
        LocalDate nowdate = LocalDate.now();
        LocalDate ofdate = LocalDate.of(2013,11,21);
        System.out.println("오늘 날짜=" + nowdate);

        //계산(불변)
        ofdate = ofdate.plusDays(10);
        System.out.println("지정 날짜+10d = " +ofdate);


    }
}

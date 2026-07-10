package nested.anonymous.ex;

import java.util.Random;

public class ex1main {
    public static void hellodice(){
        System.out.println("프로그램 시작");
        //코드 조각 시작
        int randomvalue = new Random().nextInt(6)+1;
        System.out.println("주사위 = " + randomvalue);
        //코드 조각 종료
        System.out.println("프로그램 종료");
    }

    public static void  hellosum(){
        System.out.println("프로그램 시작");

        //코드 조각 시작
        for (int i = 0; i < 3; i++) {
            System.out.println("i = " + i);
        }
        System.out.println("프로그램 종료");
    }

    public static void main(String[] args) {
        hellodice();
        hellosum();
    }
}

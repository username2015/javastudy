package nested.anonymous.ex;

import java.util.Random;

public class ex1refmainv1 {
    public static void hello(process process){
        System.out.println("프로그램 시작");
        //코드 조각 시작
        process.run();
        //코드 조각 종료
        System.out.println("프로그램 종료");
    }
    static  class dice implements process{
        @Override
        public void run() {
            int randomvalue = new Random().nextInt(6)+1;
            System.out.println("주사위 = " + randomvalue);
        }
    }
    static  class sum implements  process{
        @Override
        public void run() {
            for (int i = 0; i < 3; i++) {
                System.out.println("i = " + i);
            }
        }
    }
    public static void main(String[] args) {
        dice dice =new dice();
        sum sum = new sum();
        hello(dice);
        hello(sum);
    }
}

package lang.math;

import java.util.Random;

public class randommain {
    public static void main(String[] args) {
        Random random = new Random();
        //Random random = new Random(1); //seed가 같으면 random의 결과가 같다.
        int randomint = random.nextInt();
        System.out.println("randomint: " + randomint);

        double randomdouble = random.nextDouble(); //0.0d ~1.0d
        System.out.println("randomdouble: " + randomdouble);

        boolean randomboolean = random.nextBoolean();
        System.out.println("randomboolean: " + randomboolean);
        //범위 조회
        int randomrange1 = random.nextInt(10);//0~9까지 출력
        System.out.println("0~9: " + randomrange1);

        int randomrange2 = random.nextInt(10)+1;//1~10까지 출력
        System.out.println("1~10: " + randomrange2);
    }
}

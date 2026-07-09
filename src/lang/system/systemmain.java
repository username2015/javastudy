package lang.system;

import java.util.Arrays;

public class systemmain {
    public static void main(String[] args) {
        //현재 시간(밀리초)를 가져온다.
        long currenttimemillis = System.currentTimeMillis();
        System.out.println("currenttimemillis = " + currenttimemillis);

        //현재 시간(나노초)를 가져온다
        long currentimenano = System.nanoTime();
        System.out.println("currenttimenano = " + currentimenano);

        //환경 변수를 읽는다.
        System.out.println("getenv= " + System.getenv());

        //시스템 속성을 읽는다.
        System.out.println("properties = " + System.getProperties());
        System.out.println("java version: " + System.getProperty("java.version"));

        //배열을 고속으로 복사한다
        char[] originalarray  = {'h','e','l','l','o'};
        char[] copiedarray = new char[5];
        System.arraycopy(originalarray,0,copiedarray,0,originalarray.length);

        //배열 출력
        System.out.println("copiedarray = " + copiedarray);
        System.out.println("copiedarray = " + Arrays.toString( copiedarray));

        //프로그램 종료
        System.exit(0);
    }
}

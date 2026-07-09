package lang.wrapper;

public class wrappervsprimitive {
    public static void main(String[] args) {
        int iterations = 1_000_000_000; //반복 횟수 설정 10억
        long startime, endtime;
        //기본형 long 사용  시간:254ms
//        long sumprimitive =0;
//        startime = System.currentTimeMillis();
//        for(int i =0; i<iterations; i++){
//            sumprimitive +=i;
//        }
        //래퍼 클래스 long 사용
        Long sumwrapper =0L;
        startime = System.currentTimeMillis();
        for(int i =0; i<iterations; i++){
            sumwrapper +=i; //오토 박싱 발생
        }
        endtime = System.currentTimeMillis();
        System.out.println("sumprimitive = " + sumwrapper);
        System.out.println("기본 자료형 long 실행 시간:" + (endtime - startime) + "ms");

    }
}

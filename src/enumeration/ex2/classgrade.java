package enumeration.ex2;
//타입 안전 열거형 패턴을 사용하면 이렇게 나열한 항목만 사용할 수 있다는 것이 핵심이다.
//쉽게 이야기해서 String 처럼 아무런 문자열이나 다 사용할 수 있는 것이 아니라 우리가 나열한 항목만 사용할 수 있다
//장점: 타입 안전성 향상, 데이터 일관성
public class classgrade {
    public static final  classgrade basic = new classgrade(); // x001
    public static final  classgrade gold = new classgrade(); //x002
    public static final  classgrade diamond = new classgrade(); // x003

    //private 생성자 추가
    private classgrade(){

    }

}

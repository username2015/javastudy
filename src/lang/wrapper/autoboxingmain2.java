package lang.wrapper;

public class autoboxingmain2 {
    public static void main(String[] args) {
        //primitive -> wrapper
        int value = 7;
        Integer boxedvalue = value; // 오토 박싱(auto-boxing)

        //wrapper -> primitive
        int unboxedvalue = boxedvalue; // 오토 언박싱(auto-unboxing)
        System.out.println("boxedvalue = " + boxedvalue);
        System.out.println("unboxedvalue = " + unboxedvalue);

        // 컴파일러가 개발자 대신에 valueof , xxxvalue()등의 코드를 추가해주는 기능이다.
        // 기본형과 래퍼형을 서로 편리하게 변환할 수 있다.

    }
}

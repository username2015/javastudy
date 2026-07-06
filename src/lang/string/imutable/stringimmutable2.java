package lang.string.imutable;

public class stringimmutable2 {
    public static void main(String[] args) {
        String str1 = "hello";
        String str2 = str1.concat("java");
        System.out.println("str = " + str1);

        //String 클래스는 불변으로 설계되어 잇어서 사이드 이펙트가 발생하지 않는다
    }
}

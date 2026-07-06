package lang.string.method;

public class stringutilsmain1 {
    public static void main(String[] args) {
        int num = 100;
        boolean bool = true;
        Object object = new Object();
        String str = "Hello, Java!";

        //valueof 메서드
        String numstring = String.valueOf(num);
        System.out.println("숫자의 문자열 값: " + numstring);
        String boolstring = String.valueOf(bool);
        System.out.println("불리언의 문자열 값: " + boolstring);
        String objstring = String.valueOf(object);
        System.out.println("객체의 문자열 값: " + objstring);

        //문자 + x -> 문자
        String numstring2 = "" + num;
        System.out.println("빈문자열 + num: " +numstring2);

        //tochararry 메서드
        char[] strchararray = str.toCharArray();
        System.out.println("문자열을 문자 배열로 변환: " + strchararray);
        for (char c : strchararray) {
            System.out.print(c);
        }
        System.out.println();
    }
}

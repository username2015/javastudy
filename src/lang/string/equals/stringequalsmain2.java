package lang.string.equals;

public class stringequalsmain2 {
    public static void main(String[] args) {
        String str1 = new String("hello");
        String str2 = new String("hello");
        System.out.println("메서드 호출 비교1" + issame(str1,str2));

        String str3 = "hello";
        String str4 = "hello";
        System.out.println("메서드 호출 비교2: " + issame(str3,str4));

    }
    private static boolean issame(String x, String y){
       // return  x == y;
        return x.equals(y); //new String 으로 문자열을 생성할지 아니면 그냥 String으로 문자열을 생성할지 몰라서 equals를 써야 한다

    }
}

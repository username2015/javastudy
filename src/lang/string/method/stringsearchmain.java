package lang.string.method;

public class stringsearchmain {
    public static void main(String[] args) {
        String string = "Hello, Java! Welcome to Java world.";

        System.out.println("문자열에 'Java'가 포함되어 있는지: " + string.contains("Java"));
        System.out.println("'Java'의 첫 번째 인덱스: " + string.indexOf("Java"));
        System.out.println("인덱스 10부터 'Java'의 인덱스: " + string.indexOf("Java",10));
        System.out.println("'Java'의 마지막 인덱스: " + string.lastIndexOf("Java"));
    }
}

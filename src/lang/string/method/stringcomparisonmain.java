package lang.string.method;

public class stringcomparisonmain {
    public static void main(String[] args) {
        String str1 = "Hello, Java";
        String str2 = "hello, java";
        String str3 = "Hello, World!";

        System.out.println("str1 equals str2: " + str1.equals(str2));
        System.out.println("str1 equalsignorecase str2: " + str1.equalsIgnoreCase(str2));
        System.out.println("'b' compareto 'a': " + "b".compareTo("a"));
        System.out.println("str1 compareto str3: " + str1.compareTo(str3));
        System.out.println("str1 compareto str2: " + str1.compareToIgnoreCase(str2));

        System.out.println("str1 starts with 'Hello': " + str1.startsWith("Hello"));
        System.out.println("str1 starts with 'Java!': " + str1.endsWith("Java!"));
    }
}

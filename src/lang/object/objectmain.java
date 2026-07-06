package lang.object;

public class objectmain {
    public static void main(String[] args) {
        child child = new child();
        child.childmethod();
        child.parentmethod();

        //toString()은 object클래스의 메서드
        String  string = child.toString();
        System.out.println(string);
    }
}

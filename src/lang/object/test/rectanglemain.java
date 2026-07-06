package lang.object.test;

public class rectanglemain {
    public static void main(String[] args) {
        rectangle rect1 = new rectangle(100,20);
        rectangle rect2 = new rectangle(100,20);
        System.out.println(rect1);
        System.out.println(rect2);
        System.out.println(rect1 == rect2);
        System.out.println(rect1.equals(rect2));
    }
}

package lang.object.poly;

public class objectpoltexample2 {
    public static void main(String[] args) {
        dog dog = new dog();
        car car = new car();
        Object object = new Object(); // object인스턴스도 만들 수 있다.

        Object[] objects = {dog,car, object};
        size(objects);

    }
    private static  void  size(Object[] objects){
        System.out.println("전달된 객체의 수는 : " + objects.length);
    }
}

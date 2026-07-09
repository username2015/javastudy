package lang.clazz;

public class classcreatemain {
    public static void main(String[] args) throws Exception {
        Class helloclass = hello.class;
        //Class helloclass = Class.forName("lang.clazz.hello");

        hello hello = (hello)   helloclass.getDeclaredConstructor().newInstance();//getDeclaredConstructor 생성자를 선택한다
        //newInstance 선택된 생성자를 기반으로 인스턴스 생성
        String result = hello.hello();
        System.out.println("result =" + result);
    }
}

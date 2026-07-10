package nested.test;

public class anonymousmain {
    public static void main(String[] args) {
        hello hello = new hello() {

            @Override
            public void hello() {
                System.out.println("hello.hello");
            }
        };
        hello.hello();
    }
}

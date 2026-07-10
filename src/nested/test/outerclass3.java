package nested.test;

public class outerclass3 {
    public void mymethod(){
        class localclass{
            public void  hello(){
                System.out.println("localclass.hello");
            }
        }
        localclass local = new localclass();
        local.hello();
    }
}

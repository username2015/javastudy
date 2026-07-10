package nested.test;

public class outerclass2main {
    public static void main(String[] args) {
        outerclass2 outer  = new outerclass2();
        outerclass2.inner inner = outer.new inner();
        inner.hello();
    }
}

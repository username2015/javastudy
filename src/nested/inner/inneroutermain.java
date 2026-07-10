package nested.inner;

public class inneroutermain {
    public static void main(String[] args) {
        innerouter outer = new innerouter();
        innerouter.inner inner = outer.new inner(); //outer의 참조값을 보관한다
        inner.print();
        System.out.println("innerclass = " + inner.getClass());

    }
}

package lang.immutable.change;

public class mutablemain {
    public static void main(String[] args) {
        mutableobj obj = new mutableobj(10);
        obj.add(20);
        System.out.println("obj = "+obj.getValue());
    }
}

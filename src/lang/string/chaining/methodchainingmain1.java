package lang.string.chaining;

public class methodchainingmain1 {
    public static void main(String[] args) {
        valueadder adder = new valueadder();
        adder.add(1);
        adder.add(2);
        adder.add(3);

        int result = adder.getValue();
        System.out.println("result = " + result);
    }
}

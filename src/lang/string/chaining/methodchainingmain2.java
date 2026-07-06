package lang.string.chaining;

public class methodchainingmain2 {
    public static void main(String[] args) {
        valueadder adder = new valueadder();
        valueadder adder1 = adder.add(1);
        valueadder adder2 = adder.add(2);
        valueadder adder3 = adder.add(3);

        int result = adder3.getValue();
        System.out.println("result = " + result);
    }
}

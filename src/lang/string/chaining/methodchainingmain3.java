package lang.string.chaining;

public class methodchainingmain3 {
    public static void main(String[] args) {
        valueadder adder = new valueadder();
        int result = adder.add(1).add(2).add(3).getValue();
        // 반환타입이 자기 자신이므로 자기 주소 값을 반환하므로 참조값에는 .으로 접근할수 있다
        // 계속 체인처럼 연결 되어있어서 체인닝이라고 한다
        System.out.println("result = " + result);
    }
}

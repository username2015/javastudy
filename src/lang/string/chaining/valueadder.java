package lang.string.chaining;

public class valueadder {
    private int value;

    public valueadder  add(int addvalue){
        value += addvalue;
        return this;
    }

    public int getValue() {
        return value;
    }
}

package lang.immutable.change;

public class mutableobj {
    private int value;

    public mutableobj(int value){
        this.value = value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public  void  add(int addvalue){
        value = value + addvalue;
    }
}

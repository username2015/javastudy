package lang.immutable.change;

public class immutavleobj {
    private final  int value;

    public immutavleobj(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
    public  immutavleobj add(int addvalue){
        int result = value + addvalue;
        //immutavleobj immutavleobj = new immutavleobj(result);
        return new immutavleobj(result);
    }

}

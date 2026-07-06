package lang.wrapper;

public class Myinteger {
    private final int value;

    public Myinteger(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
    public  int compareto(int target){
        if(value < target){
            return  -1;
        }else if(value > target){
            return  1;
        }else{
            return 0;
        }
    }

    @Override
    public String toString() {
        return String.valueOf(value); // 숫자를 문자로 변경
    }
}

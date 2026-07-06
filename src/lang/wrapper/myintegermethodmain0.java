package lang.wrapper;
//int,double 같은 기본형이다. 기본형은 객체가 아니기 때문에 한계가존재
//null 값을 가질 수 없다. 객체가 아님 기본형은 객체가 아니므로 메서드를 제공할 수 없다
public class myintegermethodmain0 {
    public static void main(String[] args) {
        int value = 10;
        //ex value.compareto같은 매서드를 사용할수 없다 int형이라
        int i1 = compareto(value,5);
        int i2 = compareto(value,10);
        int i3 = compareto(value,20);
        System.out.println("i1 = " + i1);
        System.out.println("i2 = " + i2);
        System.out.println("i3 = " + i3);
    }
    public static int compareto(int value, int target){
        if(value < target){
            return  -1;
        }else if(value > target){
            return  1;
        }else{
            return 0;
        }
    }
}

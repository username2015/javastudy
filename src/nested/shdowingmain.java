package nested;

public class shdowingmain {
    public int value =1;
    class  inner{
        public int value =2;
        void go(){
            int value = 3;
            System.out.println("value = " + value);
            System.out.println("this.value = " + this.value);
            System.out.println("shdowingmain.value = " +shdowingmain.this.value);
        }
    }

    public static void main(String[] args) {
        shdowingmain main = new shdowingmain();
        inner inner = main.new inner();
        inner.go();
    }
}

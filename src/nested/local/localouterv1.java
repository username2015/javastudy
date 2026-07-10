package nested.local;

public class localouterv1 {
    private int outinstancevar = 3;
    public void process(int paramvar){
        int localvar = 1;

        class localprinter{
            int value =0;
            public void printdate(){
                System.out.println("value= " + value);
                System.out.println("localvar= " + localvar);
                System.out.println("paramvar= " + paramvar);
                System.out.println("outinstancevar=" + outinstancevar);
            }
        }
        localprinter printer = new localprinter();
        printer.printdate();
    }

    public static void main(String[] args) {
        localouterv1 localouterv1 = new localouterv1();
        localouterv1.process(2);
    }
}

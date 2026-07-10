package nested.local;

public class localouterv2 {
    private int outinstancevar = 3;
    public void process(int paramvar){
        int localvar = 1;

        class localprinter implements printer{
            int value =0;
            @Override
            public void print() {
                System.out.println("value= " + value);
                System.out.println("localvar= " + localvar);
                System.out.println("paramvar= " + paramvar);
                System.out.println("outinstancevar=" + outinstancevar);
            }
        }
        localprinter printer = new localprinter();
        printer.print();
    }

    public static void main(String[] args) {
        localouterv2 localouterv1 = new localouterv2();
        localouterv1.process(2);
    }
}

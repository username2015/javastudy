package nested.anonymous;

import nested.local.printer;

public class anonymousouter {
    private int outinstancevar = 3;
    public void process(int paramvar){
        int localvar = 1;
        printer printer = new printer(){
            int value =0;

            @Override
            public void print() {
                System.out.println("value= " + value);
                System.out.println("localvar= " + localvar);
                System.out.println("paramvar= " + paramvar);
                System.out.println("outinstancevar=" + outinstancevar);
            }
        };
        printer.print();
        System.out.println("printer.class = " + printer.getClass());
    }

    public static void main(String[] args) {
        anonymousouter main = new anonymousouter();
        main.process(2);
    }
}

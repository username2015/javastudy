package lang.string.builder;

public class loopstringmain {
    public static void main(String[] args) {
        long starttime = System.currentTimeMillis();
        String result = "";
        for(int i = 0; i< 100000; i++){
            result += "Hello Java";
        }
        long endtime = System.currentTimeMillis();

        System.out.println("result = " + result);
        System.out.println("time = " + (endtime - starttime) + "ms");
    }
}

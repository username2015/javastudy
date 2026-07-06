package lang.string.test;

public class testString5 {
    public static void main(String[] args) {
        String str = "hello.txt";
        String ext = ".txt";
        int extindex = str.indexOf(ext);
        String filename = str.substring(0,extindex);
        String extname = str.substring(extindex);
        System.out.println("filename = " +filename);
        System.out.println("extname = " + extname);
    }
}

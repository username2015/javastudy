package lang.immutable.test;

public class mydatemain {
    public static void main(String[] args) {
        mydate date1 = new mydate(2024,1,1);
        mydate date2 = date1;
        System.out.println("date1" + date1);
        System.out.println("date2" + date2);

        System.out.println("2025 -> date1");
        date1.setYear(2025);
        System.out.println("date1" + date1);
        System.out.println("date2" + date2);
    }
}

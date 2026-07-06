package lang.immutable.test;

public class immutablemydatemain {
    public static void main(String[] args) {
        immutablemydate date1 = new immutablemydate(2024,1,1);//x001
        immutablemydate date2 = date1;//date1,date2 == x001
        System.out.println("date1 = " + date1);
        System.out.println("date2 = " + date2);

        System.out.println("2025 -> date1");
        //date1.setYear(2025);
        //date2 = new immutablemydate(2025,1,1);
        date1 =  date1.withYear(2025);//x002
        System.out.println("date1 = " + date1); //x001
        System.out.println("date2 = " + date2); // x002
    }
}

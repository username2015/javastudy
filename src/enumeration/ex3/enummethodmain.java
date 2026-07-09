package enumeration.ex3;


import java.util.Arrays;

public class enummethodmain {
    public static void main(String[] args) {

        //모든 enum반환
        grade[] values = grade.values();
        System.out.println("values = " + Arrays.toString(values));
        for (grade value : values) {
            System.out.println("name = " + value.name()+ ", ordinal=" + value.ordinal());
        }
        //string -> enum 변환 잘못된 문자면 IllegalArgumentException 발생
        String input = "gold";
        grade gold = grade.valueOf(input);
        System.out.println("gold = " + gold); // tostrung() 오버라이딩 기능

    }
}

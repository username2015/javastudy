package lang.wrapper;

public class wrapperclassmain {
    public static void main(String[] args) {
        Integer newinterger = new Integer(10); // 삭제 예정, 대신에 valueOf()를 사용
        Integer integerobj = Integer.valueOf(10);//-129~127 자주 사용하는 숫자 값 재사용, 불변
        Long longobj = Long.valueOf(100);
        Double doubleobj = Double.valueOf(10.5);
        System.out.println("newinterger = " + newinterger);
        System.out.println("integerobj = " + integerobj);
        System.out.println("longobj = " + longobj);
        System.out.println("doubleobj = " + doubleobj);

        System.out.println("내부 값 읽기");
        int intvalue = integerobj.intValue();
        System.out.println("intvalue = " + intvalue);
        long longvalue = longobj.longValue();
        System.out.println("longvalue = " + longvalue);
        System.out.println("비교");
        System.out.println("==: " + (newinterger == integerobj)); //참조 값을 비교 한다
        System.out.println("equals: " + (newinterger.equals(integerobj)));

    }
}

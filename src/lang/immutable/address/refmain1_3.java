package lang.immutable.address;

public class refmain1_3 {
    public static void main(String[] args) {
        //참조형 변수는 하나의 인스턴스를 공유할 수 있다.
        address a = new address("서울");
        address b = a;
        System.out.println("a = " + a);
        System.out.println("b = " + b);

        change(b,"부산");
        System.out.println("a = " + a);
        System.out.println("b = " + b);

    }

    private static void change(address address, String changeaddress){
        System.out.println("주소 값을 변경합니다 -> " + changeaddress);
        address.setValue(changeaddress);
    }
}

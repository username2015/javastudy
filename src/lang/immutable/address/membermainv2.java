package lang.immutable.address;

public class membermainv2 {
    public static void main(String[] args) {
        immutableaddress address = new immutableaddress("서울");
        memberv2 membera = new memberv2("회원a",address);
        memberv2 memberb = new memberv2("회원b",address);

        // 회원 a,b의 처음 주소는 모두 서울
        System.out.println("membera = " + membera);
        System.out.println("memberb = " + memberb);

        //회원 b의 주소를 부산으로 변경해야함
        //memberb.getAddress().setValue("부산");
        memberb.setAddress(new immutableaddress("부산"));
        System.out.println("부산 -> memberb.address");
        System.out.println("membera = " + membera);
        System.out.println("memberb = " + memberb);
    }
}

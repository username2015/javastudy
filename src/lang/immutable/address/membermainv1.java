package lang.immutable.address;

public class membermainv1 {
    public static void main(String[] args) {
        address address = new address("서울");
        memberv1 membera = new memberv1("회원a",address);
        memberv1 memberb = new memberv1("회원b",address);

        // 회원 a,b의 처음 주소는 모두 서울
        System.out.println("membera = " + membera);
        System.out.println("memberb = " + memberb);

        //회원 b의 주소를 부산으로 변경해야함
        memberb.getAddress().setValue("부산");
        System.out.println("부산 -> memberb.address");
        System.out.println("membera = " + membera);
        System.out.println("memberb = " + memberb);
    }
}

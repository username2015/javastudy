package nested.nested;

public class nestedouter {
    private static  int outclassvalue = 3;
    private  int outinstancevalue = 2;

    static class  nested{
        private  int nestedinstancevalue = 1;
        public void print(){
            //자신의 멤버에 접근
            System.out.println(nestedinstancevalue);
            //바깥 클래스의 인스턴스 멤버에 접근에는 접근할 수 없다.
            //System.out.println(outinstancevalue);

            //바깥 클래스의 클래스 멤버에는 접근할 수 있다. private도 접근 가능
            System.out.println(nestedouter.outclassvalue);
        }
    }
}

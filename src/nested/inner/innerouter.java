package nested.inner;

public class innerouter {

    private  static  int outclassvalue = 3;
    private  int outinstnacevalue = 2;

    class inner{
        private  int innerinstancevalue = 1;
        public void  print(){
            //자기 자신에 접근
            System.out.println(innerinstancevalue);
            //외부 클래스의 인스턴스 멤버에 접근 가능, private도 접근 가능
            System.out.println(outinstnacevalue);

            //외부 클래스의 클래스 멤버에는 접근 가능, private도 접근 가능
            System.out.println(outclassvalue);
        }
    }
}

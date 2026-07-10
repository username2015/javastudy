package nested.local;

import java.lang.reflect.Field;

public class localouterv4 {
    private int outinstancevar = 3;

    public printer process(int paramvar){
        int localvar = 1;//지역 변수는 스택 영역(프레임)이 종료되는 순간 함께 제거된다.
        class localprinter implements printer{
            int value =0;
            @Override
            public void print() {
                //인스턴스는 지역 변수보다 더 오래 살아남는다.
                System.out.println("value= " + value);
                System.out.println("localvar= " + localvar);
                System.out.println("paramvar= " + paramvar);
                System.out.println("outinstancevar=" + outinstancevar);
            }
        }
        localprinter printer = new localprinter();
        //만약 localvar의 값을 변경한다면?
        //localvar = 10;
        //printer.print();를 여기서 실행하지 않고 printer 인스턴스만 반환한다.
        return printer;
    }

    public static void main(String[] args) {
        localouterv4 localouter = new localouterv4();
       printer printer = localouter.process(2);
       //printer.print()를 나중에 실행한다. process()의 스택 프레임이 사라진 이후에 실행
        printer.print();

        //추가
        System.out.println("필드 확인");
        Field[] fields = printer.getClass().getDeclaredFields();
        for (Field field : fields) {
            System.out.println("field = " + field);
        }
    }
}
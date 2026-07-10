package nested.inner.ex1;

//car에서만 사용
public class engine {
    private Car car;
    public  engine(Car car){
        this.car =car;
    }
    public  void  start(){
        System.out.println("충전 레벨 확인: " +car.getchargelevel());
        System.out.println(car.getmodel() + "의 엔진을 구동합니다.");
    }
}

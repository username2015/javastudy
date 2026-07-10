package nested.inner.ex2;


public class Car {
    private String model;
    private int chargelevel;
    private engine engine;

    public Car(String model, int chargelevel) {
        this.model = model;
        this.chargelevel = chargelevel;
        this.engine = new engine();
    }

//    //engine에서만 사용하는 메서드
//    public String getmodel() {
//        return model;
//    }
//    //engine에서만 사용하는 메서드
//    public int getchargelevel() {
//        return chargelevel;
//    }

    public void start(){
        engine.start();
        System.out.println(model + "시작 완료");
    }

    //car에서만 사용
    private class engine {
//        private Car car;
//        public  engine(Car car){
//            this.car =car;
//        }
        public  void  start(){
            System.out.println("충전 레벨 확인: " +chargelevel);
            System.out.println(model + "의 엔진을 구동합니다.");
        }
    }

}

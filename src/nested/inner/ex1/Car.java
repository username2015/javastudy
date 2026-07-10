package nested.inner.ex1;

public class Car {
    private String model;
    private int chargelevel;
    private engine engine;

    public Car(String model, int chargelevel) {
        this.model = model;
        this.chargelevel = chargelevel;
        this.engine = new engine(this);
    }

    //engine에서만 사용하는 메서드
    public String getmodel() {
        return model;
    }
    //engine에서만 사용하는 메서드
    public int getchargelevel() {
        return chargelevel;
    }

    public void start(){
        engine.start();
        System.out.println(model + "시작 완료");
    }
}

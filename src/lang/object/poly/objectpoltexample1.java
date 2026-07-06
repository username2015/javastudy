package lang.object.poly;

public class objectpoltexample1 {
    public static void main(String[] args) {
        dog dog = new dog();
        car car = new car();

        action(dog);
        action(car);
    }

    private static void  action(Object obg){
        //obj.sound(); // 컴파일 오류 object는 sound()가 없음
        //obj.move(); // 컴파일 오류 , object는 move() 가 없음


        //객체에 맞는 다운 캐스팅 필요
        if (obg instanceof  dog dog){
            dog.sound();
        }else if( obg instanceof  car car){
            car.move();
        }
    }
}

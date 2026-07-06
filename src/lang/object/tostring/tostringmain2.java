package lang.object.tostring;

public class tostringmain2 {
    public static void main(String[] args) {
        car car = new car("model y");
        dog dog1 = new dog("멍멍이1",1);
        dog dog2 = new dog("멍멍이2",2);

        System.out.println("1단순 tostring 호출");
        System.out.println(car.toString());
        System.out.println(dog1.toString());
        System.out.println(dog2.toString());

        System.out.println("2 println 내부에서 tostring 호출");
        System.out.println(car);
        System.out.println(dog1);
        System.out.println(dog2);

        System.out.println("3 object 다형성 활용");
        objectprinter.print(car);
        objectprinter.print(dog1);
        objectprinter.print(dog2);

        String refvalue =Integer.toHexString(System.identityHashCode(dog1));
        System.out.println("refvalue = " + refvalue);
    }
}

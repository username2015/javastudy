package lang.object.tostring;

public class dog {
    private  String dogname;
    private int age;

    public dog(String dogname, int age) {
        this.dogname = dogname;
        this.age = age;
    }
    @Override
    public  String toString(){
        return "dogname=" + dogname + "/" + "age=" + age;
    }
}

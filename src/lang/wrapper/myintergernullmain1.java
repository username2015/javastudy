package lang.wrapper;

public class myintergernullmain1 {
    public static void main(String[] args) {
        Myinteger[] intarr = {new Myinteger(-1),new Myinteger(0),new Myinteger(1)};
        System.out.println(findvalue(intarr,-1));
        System.out.println(findvalue(intarr,0));
        System.out.println(findvalue(intarr,1));
        System.out.println(findvalue(intarr,100));
    }
    private static  Myinteger findvalue(Myinteger[] intarr, int target){
        for (Myinteger myinteger : intarr) {
            if(myinteger.getValue() == target){
                return myinteger;
            }
        }
        return null;
    }
}

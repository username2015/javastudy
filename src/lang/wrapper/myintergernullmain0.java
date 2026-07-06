package lang.wrapper;

public class myintergernullmain0 {
    public static void main(String[] args) {
        int[] intarr = {-1,0,1,2,3};
        System.out.println(findvalue(intarr,-1));
        System.out.println(findvalue(intarr,0));
        System.out.println(findvalue(intarr,1));
        System.out.println(findvalue(intarr,100));
        //값을 못찾은 사애도 필요하지만 메서드에서 -1을 반환한다 리턴 값을 꼭 있어한다
    }
    private static  int findvalue(int[] intarr, int target){
        for (int value : intarr) {
            if(value == target){
                return value;
            }
        }
        return -1;
    }
}

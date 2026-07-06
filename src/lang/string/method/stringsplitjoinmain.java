package lang.string.method;

public class stringsplitjoinmain {
    public static void main(String[] args) {
        String str = "Apple,Banana,Orange";
        //split()
        String[] splitstr =  str.split(",");
        for (String s : splitstr) {
            System.out.println(s);
        }

        //join 메서드 없이 구현
       String joinstr = "";
//        for (String string : splitstr) {
//            joinstr += string + "-";
//        }
        for(int i =0; i<splitstr.length; i++){
            String string = splitstr[i];
            joinstr += string;
            if(i != splitstr.length-1){
                joinstr += "-";
            }

        }
        System.out.println("joinstr = " + joinstr);


        //join()
        String.join("-","A","B","C");
        System.out.println("연결된 문자열 = " + joinstr);

        //문자열 배열 연결
        String result = String.join("-",splitstr);
        System.out.println("result = " + result);
    }
}

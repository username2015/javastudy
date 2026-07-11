package exception.ex1;


import java.util.Scanner;

public class mainv1 {
    public static void main(String[] args) {
        //networkservicev1_1 networkservice = new networkservicev1_1();
       // networkservicev1_2 networkservice = new networkservicev1_2();
        networkservicev1_3 networkservice = new networkservicev1_3();

        Scanner scanner = new Scanner(System.in);
        while(true){
            System.out.print("전송할 문자: ");
            String input = scanner.nextLine();
            if(input.equals("exit")){
                break;
            }
            networkservice.sendmessage(input);
            System.out.println();
        }
        System.out.println("프로그램을 정상 종료합니다.");
    }
}

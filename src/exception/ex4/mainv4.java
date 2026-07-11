package exception.ex3;

import java.util.Scanner;

public class mainv3 {
    public static void main(String[] args){
        //networkservicev3_1 networkservice = new networkservicev3_1();
        networkservicev3_2 networkservice = new networkservicev3_2();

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

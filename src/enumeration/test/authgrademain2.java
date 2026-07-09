package enumeration.test;

import java.util.Scanner;

public class authgrademain2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("당신의 등급을 입력하세요[guest,login,admin]");
        String grade = scanner.nextLine();

        Authgrade authgrade = Authgrade.valueOf(grade.toLowerCase());
        System.out.println("당신의 등급은 " + authgrade.getDescription() + "입니다.");


        System.out.println("==메뉴 목록==");
        if(authgrade.getLevel() > 0){
            System.out.println("- 메인 화면");
        }
        if(authgrade.getLevel() >1){
            System.out.println("- 이메일 관리 화면");
        }
        if(authgrade.getLevel() > 2){
            System.out.println("관리자 화면");
        }

    }
}

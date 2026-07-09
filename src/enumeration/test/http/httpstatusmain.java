package enumeration.test.http;

import java.util.Scanner;

public class httpstatusmain {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("HTTP CODE: ");
        int httpcodeinput =scanner.nextInt();

        Httpstauts stauts = Httpstauts.findByCode(httpcodeinput);
        if(stauts == null){
            System.out.println("정의되지 않은 코드");
        }else{
            System.out.println(stauts.getCode() + " " + stauts.getMessage());
            System.out.println("issucess = " + stauts.issuccess());
        }
    }
}

package lang.string.method;

import java.util.Locale;

public class stringchangemain2 {
    public static void main(String[] args) {
        String strwithspaces= "      Java Programming";

        System.out.println("소문자로 변환: " +strwithspaces.toLowerCase());
        System.out.println("대문자로 변환: " + strwithspaces.toUpperCase());

        System.out.println("공백 제거(trim): '" +strwithspaces.trim() + "'" ); // space 공백만 제거
        System.out.println("공백 제거(strip): '" +strwithspaces.strip() + "'" ); // space와 유니코드 공백 제거
        System.out.println("앞 공백 제거(strip): '" +strwithspaces.stripLeading() + "'" );
        System.out.println("뒤 공백 제거(strip): '" +strwithspaces.stripTrailing() + "'" );

    }
}

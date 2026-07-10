package time.test;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Scanner;

public class testcalendarprinter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("년도를 입력하세요: ");
        int year = scanner.nextInt();

        System.out.println("월을 입력하세요: ");
        int month = scanner.nextInt();

        printcalender(year,month);
    }

    private static void printcalender(int year, int month) {
        LocalDate firstdayofmonth = LocalDate.of(year,month,1);
        LocalDate firstdayofnextmonth = firstdayofmonth.plusMonths(1);

        //월요일=1 .... 일요일 =7
        int offsetweekdays =firstdayofmonth.getDayOfWeek().getValue() % 7;
        System.out.println("Su Mo Tu We Th Fr Sa");
        for (int i = 0; i < offsetweekdays; i++) {
            System.out.println("   ");
        }
        LocalDate dayiterator = firstdayofmonth;
        while (dayiterator.isBefore(firstdayofnextmonth)){
            System.out.printf("%2d ", dayiterator.getDayOfMonth());
            System.out.println(dayiterator.getDayOfMonth() + " ");
            if(dayiterator.getDayOfWeek() == DayOfWeek.SATURDAY){
                System.out.println();
            }
            dayiterator = dayiterator.plusDays(1);
        }
    }
}

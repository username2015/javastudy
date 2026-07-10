package nested.test.ex1;

public class librarymain {
    public static void main(String[] args) {
        library libraray = new library(4);
        libraray.addbook("책1","저자1");
        libraray.addbook("책2","저자2");
        libraray.addbook("책3","저자3");
        libraray.addbook("자바 orm표준 jpa 프로그래밍","김영한");
        libraray.addbook("onemorething","잡스");
        libraray.showbooks(); // 도서관의 모든 도서 정보 출력
    }
}

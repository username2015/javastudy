package nested.test.ex1;

public class library {
    private  book[] books;
    private  int bookcount;

    public library(int size) {
        books = new book[size];
        bookcount=0;

    }

    public void addbook(String title, String author) {
        if(bookcount < books.length){
            books[bookcount++] = new book(title,author);
        }else{
            System.out.println("도서관 저장 공간이 부족합니다.");
        }

    }

    public void showbooks() {
        System.out.println("== 책 목록 출력 ==");
        for (int i = 0; i < bookcount; i++) {
            book books1 =books[i];
            System.out.println("도서 제목: " +books1.title +", 책:" + books1.author);
        }
    }

    private static class  book{
        private  String title;
        private String author;

        public book(String title, String author) {
            this.title = title;
            this.author = author;
        }
    }
}

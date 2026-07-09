package enumeration.ex3;


import static enumeration.ex3.grade.*; //상수이기 때문에 스태틱 임포트를 사용해서 읽기 좋은 코드로 만든다

public class discountservice {
    public int discount(grade grade, int price){
        int discountpercent =0;

        if(grade == basic){
            discountpercent = 10;
        } else if (grade == gold) {
            discountpercent =20;
        } else if (grade == diamond) {
            discountpercent = 30;
        }else{
            System.out.println("할인 x");
        }
        return price *discountpercent/100;
    }
}

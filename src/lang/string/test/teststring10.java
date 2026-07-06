package lang.string.test;

public class teststring10 {
    public static void main(String[] args) {
        String fruits = "apple,banana,mango";

        //분리하기
        String[] splitfuits = fruits.split(",");
        for (String fruit : splitfuits) {
            System.out.println(fruit);
        }

        String joinedString = String.join("->",splitfuits);
        System.out.println("joinedString = " + joinedString);

    }
}

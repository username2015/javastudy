package lang.math.test;

public class lottogeneratormain {
    public static void main(String[] args) {
        lottogenerator generator = new lottogenerator();
        int[] lottonumbers = generator.generate();

        //생성된 로또 번호 출력
        System.out.print("로또 번호: ");
        for (int lottonumber : lottonumbers) {
            System.out.print(lottonumber+" ");
        }
    }
}

package lang.math.test;

import java.util.Random;

public class lottogenerator {
    private final Random random = new Random();
    private  int[] lottonumbers;
    private  int count;

    public int[] generate(){
        lottonumbers = new int[6];
        count =0;

        while (count<6){
            //1부터 45 사이의 숫자 생성
            int number = random.nextInt(45)+1;
            //중복되지 않은 경우에만 배열에 추가
            if(isunique(number)){
                lottonumbers[count] = number;
                count++;
            }

        }
        return  lottonumbers;
    }
    // 이미 생성된 번호와 중복되는지 검사
    private boolean isunique(int number){
        for(int i=0; i<count; i++){
            if(lottonumbers[i] == number){
                return false;
            }
        }
        return true;
    }
}

package hw2;
/*
 * 請設計一隻Java程式,計算1~10的連乘積 (1*2*3*...*10) (用while迴圈)
 */
public class MutiplyOneToTenWhile {
	
public static void main(String[] args) {
		
		int i = 1, mutiply = 1;
		//1 ~ 10 連乘
		while(i <= 10) {
			mutiply *= i;
			i++;
		}
		
		System.out.println("Mutiply Sum = " + mutiply);
	}

}

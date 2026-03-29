package hw2;
/*
 * 請設計一隻Java程式,計算1~10的連乘積 (1*2*3*...*10) (用for迴圈)
 */
public class MutiplyOneToTenFor {
	
	public static void main(String[] args) {
		
		int mutiply = 1;
		//1 ~ 10 連乘
		for(int i = 1; i <= 10 ; i++) {
			mutiply *= i;
		}
		
		System.out.println("Mutiply Sum = " + mutiply);
	}

}

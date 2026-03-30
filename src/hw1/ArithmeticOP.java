package hw1;
/*
 * 請寫一隻程式,利用System.out.println()印出以下三個運算式結果:
 * 5 + 5
 * 5 + '5'
 * 5 + "5"
 * 並請用註解各別說明答案的產生原因
 */
public class ArithmeticOP {
	
	public static void main(String[] args) {
		
		// 5 + 5 為整數相加,所以答案為10
		System.out.println(5 + 5);
		// 5 + '5' 為整數5加上字元'5'的Unicode編碼,故為5 + 53 = 58
		System.out.println(5 + '5');
		// 5 + "5"為整數加字串,所以會變成字串相加,所以答案為55
		System.out.println(5 + "5");
	}

}

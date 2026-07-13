package hw3;

import java.util.Scanner;

/*
 * 阿文很喜歡簽大樂透(1~49),但他是個善變的人,上次討厭數字是4,但這次他想要依心情決定討
   厭哪個數字,請您設計一隻程式,讓阿文可以輸入他不想要的數字(1~9),畫面會顯示他可以選擇
   的號碼與總數
   (提示:Scanner)
   (進階挑戰:輸入不要的數字後,直接亂數印出6個號碼且不得重複)
 */
public class LotteryNumber {
	
	public static void main(String[] args) {
		
		int number;
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.print("阿文請輸入討厭的數字 : ");
			
			if(sc.hasNextInt()) {
				number = sc.nextInt();
				if(number > 0 && number < 10) {
					break;
				}
			}
			else {
				System.out.println("請重新輸入數字(1-9)");
				continue;
			}
			
		};
		
		sc.close();

		System.out.println("阿文可選擇的數字 : ");
		for (int i = 1; i < 50; i++) {
			if((i - number) % 10 == 0) {
				continue;
			}
			else if(i >= number * 10 && i < (number + 1) * 10) {
				continue;
			}
			else {
				System.out.print(i + " ");
			}
		}
	}

}

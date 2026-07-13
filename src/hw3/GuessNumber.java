package hw3;

import java.util.Scanner;

/*
 * 請設計一隻程式,會亂數產生一個0~9的數字,然後可以玩猜數字遊戲,猜錯會顯示錯誤訊息,猜
   對則顯示正確訊息
   (提示:Scanner,亂數方法,無窮迴圈)
   (進階功能:產生0~100亂數,每次猜就會提示你是大於還是小於正確答案)
 */
public class GuessNumber {
	
	public static void main(String[] args) {
		
		System.out.println("開始猜數字吧!");
		int i = (int)(Math.random()*10);
		int number;
		
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.print("請輸入數字 : ");
			if(sc.hasNextInt()) {
				number = sc.nextInt();
			}
			else {
				System.out.println("請重新輸入數字(0-9)");
				continue;
			}
			if(i != number) {
				System.out.println("猜錯囉!");
			}
			else {
				System.out.println("答對了!答案就是 "+ i);
				break;
			}
		}
		
		sc.close();
	}

}

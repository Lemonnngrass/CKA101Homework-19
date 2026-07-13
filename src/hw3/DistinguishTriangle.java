package hw3;

import java.util.Scanner;

/*
 * 請設計一隻程式,使用者輸入三個數字後,輸出結果會為正三角形、等腰
   三角形、其它三角形或不是三角形
   (提示:Scanner,三角形成立條件,判斷式if else)
   (進階功能:加入直角三角形的判斷)
 */
public class DistinguishTriangle {
	
	public static void main(String[] args) {
		
		int[] number = new int[3];
		int i = 0;
		
		System.out.println("請輸入三個邊長: ");
		
		Scanner sc = new Scanner(System.in);
		
		while(i != 3) {
			
			if(sc.hasNextInt()) {
				number[i] = sc.nextInt();
				i++;
			}
			else {
				System.out.println("請輸入數字");
				continue;
			}
		}
		
		sc.close();
		
		int a = number[0] + number[1];
		int b = number[1] + number[2];
		int c = number[0] + number[2];
		
		if(a > number[2] && b > number[0] && c > number[1]) {
			
			if (number[0] == number[1] && number[1] == number[2]) {
				System.out.println("正三角形");
			}
			else if(number[0] == number[1] || number[1] == number[2] || number[0] == number[2]) {
				System.out.println("等腰三角形");
			}
			else {
				System.out.println("其他三角形");
			}
			
		}
		else {
			System.out.println("不是三角形");
		}
	}

}

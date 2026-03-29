package hw2;
/*
 * 阿文很熱衷大樂透 (1 ~ 49),但他不喜歡有4的數字,不論是個位數或是十位數。請設計一隻程式,
   輸出結果為阿文可以選擇的數字有哪些?總共有幾個?
 */
public class Lottery {
	
	public static void main(String[] args) {

		int count = 0;
		System.out.println("阿文可選的數字:");
		
		for(int i = 1; i <= 49; i++) {
			//排除4, 14, 24, 34, 44
			if((i-4)%10 == 0) {
				continue;
			}
			//排除40 - 49 的數字
			else if(i - 40 >= 0) {
				continue;
			}
			//阿文要的
			else {
				count++;
				System.out.print(i + " ");	
			}
		}
		
		System.out.println();
		System.out.println("共幾個: " + count);
	}

}

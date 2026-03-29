package hw2;
/*
 * 請設計一隻Java程式,計算1~1000的偶數和 (2+4+6+8+...+1000)
 */
public class EvenSum {
	
	public static void main(String[] args) {
		
		int sum = 0;
		//i除以2若沒有餘數就是偶數,並把該數加到sum中
		for(int i = 1; i <= 1000; i++) {
			if(i % 2 == 0) {
				sum += i;
			}
		}
		
		System.out.println("sum = " + sum);
	}

}

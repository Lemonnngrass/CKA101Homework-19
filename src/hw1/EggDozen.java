package hw1;
/*
 * 請設計一隻Java程式,計算200顆蛋共是幾打幾顆? (一打為12顆)
 */
public class EggDozen {
	
	public static void main(String[] args) {
		
		int egg = 200, dozen, piece;
		//計算幾打
		dozen = egg / 12;
		//剩餘顆數
		piece = egg % 12;
		System.out.println("200顆蛋共是"+dozen+"打"+piece+"顆");
	}

}

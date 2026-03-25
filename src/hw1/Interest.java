package hw1;
/*
 * 某人在銀行存入150萬,銀行利率為2%,如果每年利息都繼續存入銀行,請用程式計算10年後,本
 * 金加利息共有多少錢 (用複利計算,公式請自行google)
 * 複利公式 : FV = PV(1+i)^n 
 * 			FV:未來價值, PV:現在價值(本金), i:利率, n:週期
 */
public class Interest {
	
	public static void main(String[] args) {
		int PV = 1500000, n = 10;
		double i = 0.02, FV=0.0;
		
		for(int j = 1; j <= n; j++) {
			FV = PV * Math.pow((1 + i),j);
//			System.out.println(FV);
		}
		
		System.out.println(FV);
	}

}

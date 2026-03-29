package hw1;
/*
 * 請定義一個常數為3.1415(圓周率),並計算半徑為5的圓面積與圓周長
 */
public class Circle {
	
	public static void main(String[] args) {
		
		final double PI = 3.1415;
		int r = 5;
		double circleArea, circleLength;
		
		//圓面積
		circleArea = r * r * PI;
		//圓周長
		circleLength = 2 * r * PI;
		
		System.out.printf("圓面積 = %.4f%n", circleArea);
		System.out.printf("圓周長 = %.4f", circleLength);
	}

}

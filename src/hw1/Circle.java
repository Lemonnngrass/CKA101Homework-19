package hw1;
/*
 * 請定義一個常數為3.1415(圓周率),並計算半徑為5的圓面積與圓周長
 */
public class Circle {
	
	public static void main(String[] args) {
		
		final double PI = 3.1415;
		int r = 5;
		double circleArea, circleLength;
		
		circleArea = r * r * PI;
		circleLength = 2 * r * PI;
		
		System.out.printf("圓面積 = %.4f%n", circleArea);
		System.out.printf("圓周長 = %.4f", circleLength);
	}

}

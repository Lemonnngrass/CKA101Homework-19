package hw2;
/*
 * 請設計一隻Java程式,輸出結果為以下:
	A
	BB
	CCC
	DDDD
	EEEEE
	FFFFFF
 */
public class AbcTriangle {
	
	public static void main(String[] args) {
		//把字元當成整數(ASCII碼), 印出三角形
		for(int i = 'A'; i <= 'F'; i++) {
			for(int j = 0; j <= i-'A'; j++) {
				System.out.print((char)i + " ");
			}
			
			System.out.println();
		}
	}

}

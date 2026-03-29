package hw2;
/*
 * 請建立一個TestNineNine.java程式，可輸出九九乘法表
 * 一：使用for迴圈+ while迴圈
 * 二：使用for迴圈+ do while迴圈
 * 三：使用while迴圈+ do while迴圈
 */
public class TestNineNine {
	
	//一：使用for迴圈+ while迴圈
	public static void main(String[] args) {
		int i;
		
		for (i = 1; i < 10; i++) {
			int j = 1;
			while(j < 10) {
				System.out.print(i + "*" + j + "=" + i*j + "\t");
				j++;
			}
		System.out.println();
		}
	}
	
	//二：使用for迴圈+ do while迴圈
//	public static void main(String[] args) {
//		int i;
//		
//		for(i = 1; i < 10; i++) {
//			int j =1;
//			
//			do {
//				System.out.print(i + "*" + j + "=" + i*j + "\t");
//				j++;
//			}while(j < 10);
//			
//			System.out.println();
//		}
//	}
	
	//三：使用while迴圈+ do while迴圈
//	public static void main(String[] args) {
//		int i = 1;
//		
//		while(i < 10) {
//			int j = 1;
//			do {
//				System.out.print(i + "*" + j + "=" + i*j + "\t");
//				j++;
//			}while(j < 10);
//			
//		System.out.println();
//		i++;
//		}
//	}

}

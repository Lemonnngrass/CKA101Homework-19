package hw4;

import java.util.Scanner;

//請設計由鍵盤輸入三個整數,分別代表西元yyyy年,mm月,dd日,執行後會顯示是該年的第幾天
//
//例:輸入 1984 9 8 三個號碼後,程式會顯示「輸入的日期為該年第252天」
//
//(提示1:Scanner,陣列)
//(提示2:需將閏年條件加入)
//(提示3:擋下錯誤輸入:例如月份輸入為2,則日期不該超過29)
public class LeapYear {
	
	public static void main(String[] args) {
		
		int[] mday = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
		int[] leapday = {31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
		
		Scanner sc = new Scanner(System.in);
		
			int year = 0, month = 0, day = 0, allday = 0;
			System.out.println("請輸入西元yyyy年 : ");
			
			if(sc.hasNextInt()) {
				year = sc.nextInt();
			}
			else {
				System.out.println("請輸入數字!");
				sc.close(); 
				return;
			}
			
			System.out.print("請輸入mm月 : ");
			if(sc.hasNextInt()) {
				month = sc.nextInt();
				if(month < 1 || month > 12) {
					System.out.println("請輸入1-12月!");
					sc.close(); 
					return;
				}
			}
			else {
				System.out.println("請輸入數字!");
				sc.close(); 
				return;
			}
			
			System.out.print("請輸入dd日 : ");
			if(sc.hasNextInt()) {
				day = sc.nextInt();
				if(day <= 0) {
					System.out.println("日期不可為0!");
					sc.close(); 
					return;				}
				
				if(year % 400 == 0 || (year % 4 == 0 && year % 100 != 0)) {
					for(int i = 0; i < leapday.length; i ++) {
						if( month == i+1) {
							if(day > leapday[i] ) {
								System.out.println("日期錯誤!請輸入正確日期!");
							}
							else {
								allday = day;
								for(int j = 0; j < month-1; j++) {
									allday += leapday[j];
								}
								System.out.println("輸入的日期為該年第 "+ allday +" 天");
							}
							break;
						}
						
					}
				}
				else {
					for(int i = 0; i < leapday.length; i ++) {
						if( month == i+1) {
							if(day > mday[i] ) {
								System.out.println("日期錯誤!請輸入正確日期!");
							}
							else {
								allday = day;
								for(int j = 0; j < month-1; j++) {
									allday += mday[j];
								}
								System.out.println("輸入的日期為該年第 "+ allday +" 天");
							}
							break;
						}
						
					}
				}
				
			}
			else {
				System.out.println("請輸入數字!");
				sc.close(); 
				return;			
				}
			
			sc.close();
	
	}

}

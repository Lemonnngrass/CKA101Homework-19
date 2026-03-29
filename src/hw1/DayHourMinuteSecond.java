package hw1;
/*
 * 請由程式算出256559秒為多少天、多少小時、多少分與多少秒
 */
public class DayHourMinuteSecond {
	
	public static void main(String[] args) {
		
		int allsecond = 256559, days, hours, mins, secs;
		//總秒數除以一天幾秒(24*60*60)
		days = allsecond / (24*60*60);
		//剩餘不足一天的秒數
		allsecond = allsecond % (24*60*60);
		//剩餘秒數除以一小時幾秒(60*60)
		hours = allsecond / (60*60);
		//剩餘不足一小時的秒數
		allsecond = allsecond % (60*60);
		//剩餘秒數除以一分鐘幾秒(60)
		mins = allsecond / 60;
		//剩餘不足一分鐘的秒數
		secs = allsecond % 60;
		
		System.out.printf("256559秒是%d天%d時%d分%d秒", days, hours, mins, secs);

	}

}

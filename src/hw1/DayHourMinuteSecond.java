package hw1;
/*
 * 請由程式算出256559秒為多少天、多少小時、多少分與多少秒
 */
public class DayHourMinuteSecond {
	
	public static void main(String[] args) {
		
		int allsecond = 256559, days, hours, mins, secs;
		days = allsecond / (24*60*60);
		allsecond = allsecond % (24*60*60);
		hours = allsecond / (60*60);
		allsecond = allsecond % (60*60);
		mins = allsecond / 60;
		secs = allsecond % 60;
		
		System.out.printf("256559秒是%d天%d時%d分%d秒", days, hours, mins, secs);

	}

}

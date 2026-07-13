package hw4;
//班上有8位同學,他們進行了6次考試結果如下:
//	1	2	3	4	5	6	7	8
//
//	10	35	40	100	90	85	75	70
//	37	75	77	89	64	75	70	95
//	100	70	79	90	75	70	79	90
//	77	95	70	89	60	75	85	89
//	98	70	89	90	75	90	89	90
//	90	80	100	75	50	20	99	75
//請算出每位同學考最高分的次數
//(提示:二維陣列)
public class Exam {
	
	public static void main(String[] args) {
		
		int[][] score = {{10, 35, 40, 100, 90, 85, 75, 70},
						 {37, 75, 77, 89, 64, 75, 70, 95},
						 {100, 70, 79, 90, 75, 70, 79, 90},
						 {77, 95, 70, 89, 60, 75, 85, 89},
						 {98, 70, 89, 90, 75, 90, 89, 90},
						 {90, 80, 100, 75, 50, 20, 99, 75}};
		
		int[] count = {0, 0, 0, 0, 0, 0, 0, 0};
		
		for(int i = 0; i < score.length; i++) {
			
			int maxIndex = 0;
			
			for(int j = 1; j < score[i].length; j++) {
				
				if(score[i][j] > score[i][maxIndex]) {
					maxIndex = j;
				}
				
			}
			
			count[maxIndex]++;
		}
		
		for(int i = 0; i < count.length; i++) {
			System.out.println((i+1) + " 號有 " + count[i] + " 次最高分");
		}
	}

}

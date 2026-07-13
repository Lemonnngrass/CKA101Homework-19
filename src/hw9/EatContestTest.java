package hw9;

public class EatContestTest {

    public static void main(String[] args) {

        System.out.println("----- 大胃王快食比賽開始！-----");

        Thread mantou = new Thread(new EatContest("饅頭人"));
        Thread james = new Thread(new EatContest("詹姆士"));

        mantou.start();
        james.start();

        // 等待兩位選手完成
        try {
            mantou.join();
            james.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("----- 大胃王快食比賽結束！-----");
    }

}

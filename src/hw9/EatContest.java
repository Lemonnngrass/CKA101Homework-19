package hw9;

public class EatContest implements Runnable {

    private String name;

    public EatContest(String name) {
        this.name = name;
    }

    @Override
    public void run() {

        for (int i = 1; i <= 10; i++) {

            System.out.println(name + "吃第 " + i + " 個饅頭");

            try {
                int sleepTime = (int)(Math.random() * 2501) + 500;
                Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

        }

        System.out.println(name + "吃完了！");
    }

}

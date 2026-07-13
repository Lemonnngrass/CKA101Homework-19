package hw9;

public class TestWaitNotify {

    public static void main(String[] args) {

        Account account = new Account();

        Mom mom = new Mom(account);
        Brown bear = new Brown(account);

        mom.start();
        bear.start();

    }

}
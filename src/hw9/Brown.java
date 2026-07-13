package hw9;

public class Brown extends Thread {

    Account account;

    public Brown(Account account) {
        this.account = account;
    }

    public void run() {

        for (int i = 1; i <= 10; i++) {
            account.withdraw(1000);
        }

    }

}

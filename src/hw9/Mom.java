package hw9;

public class Mom extends Thread {

    Account account;

    public Mom(Account account) {
        this.account = account;
    }

    public void run() {

        for (int i = 1; i <= 10; i++) {
            account.deposit(2000);
        }

    }

}
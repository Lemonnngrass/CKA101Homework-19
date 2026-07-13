package hw9;

public class Account {

    private int balance = 0; // 帳戶餘額

    synchronized public void deposit(int money) {

        while (balance > 3000) {
            System.out.println("媽媽看到餘額超過3000，暫停匯款");

            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        balance += money;
        System.out.println("媽媽存了 " + money + " 元，帳戶共有：" + balance);

        notify();
    }

    synchronized public void withdraw(int money) {

        while (balance < money) {

            System.out.println("熊大看到帳戶沒錢，暫停提款");

            try {
                wait();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        balance -= money;

        System.out.println("熊大領了 " + money + " 元，帳戶共有：" + balance);

        if (balance <= 2000) {
            System.out.println("熊大看到餘額在2000以下，要求匯款");
            notify();
        }

    }

}
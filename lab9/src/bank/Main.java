package bank;

import java.util.Random;

public class Main {
    private static final int ACCOUNTS_COUNT = 100;
    private static final int THREADS_COUNT = 5000;

    public static void main(String[] args) throws InterruptedException {
        Random random = new Random();
        Bank bank = new Bank();

        Account[] accounts = new Account[ACCOUNTS_COUNT];
        for (int i = 0; i < ACCOUNTS_COUNT; i++) {
            accounts[i] = new Account(i, random.nextInt(1001));
        }

        long totalBefore = getTotal(accounts);
        System.out.println("Total before: " + totalBefore);

        Thread[] threads = new Thread[THREADS_COUNT];
        for (int i = 0; i < THREADS_COUNT; i++) {
            threads[i] = new Thread(() -> {
                Account from = accounts[random.nextInt(ACCOUNTS_COUNT)];
                Account to = accounts[random.nextInt(ACCOUNTS_COUNT)];
                bank.transfer(from, to, random.nextInt(501));
            });
        }
        for (Thread thread : threads) {
            thread.start();
        }
        for (Thread thread : threads) {
            thread.join();
        }

        long totalAfter = getTotal(accounts);
        System.out.println("Total after: " + totalAfter);
        System.out.println("Totals match: " + (totalBefore == totalAfter));
    }

    private static long getTotal(Account[] accounts) {
        long total = 0;
        for (Account account : accounts) {
            total += account.getBalance();
        }
        return total;
    }
}
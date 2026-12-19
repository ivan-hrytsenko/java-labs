package bank;

public class Bank {
    public void transfer(Account from, Account to, int amount) {
        if (from == to) {
            return;
        }
        Account first = from.getId() < to.getId() ? from : to;
        Account second = first == from ? to : from;
        synchronized (first) {
            synchronized (second) {
                if (from.getBalance() >= amount) {
                    from.withdraw(amount);
                    to.deposit(amount);
                }
            }
        }
    }
}
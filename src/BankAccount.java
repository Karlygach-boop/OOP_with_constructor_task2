public class BankAccount {
    String ownerName;
    double balance;

    public BankAccount(String name, double balance) {
        this.ownerName = name;
        this.balance = balance;
    }

    public String deposit(double amount) {
        if (amount <= 0) {
            return "Недостаточно средств!";
        }
        this.balance += amount;
        return "Баланс пополнен на сумму: " + amount;
    }

    public String withdraw (double amount) {
        if (amount<=0) {
            return "Неправильная сумма!";
        }
        this.balance -= amount;
        return "Сумма " + amount+" успешно снято!";
    }

 public String printBalance () {return "Остаток суммы: "+balance;}







}

public class Main {
    public static void main(String[] args) {
        BankAccount arturAccount = new BankAccount("Artur");
        BankAccount mariaAccount = new BankAccount("Maria");

        System.out.println("Artur account owner: " + arturAccount.getOwnerName());
        System.out.println("Artur account balance: " + arturAccount.getBalance());
        System.out.println("Artur account opening date: " + arturAccount.getOpeningDate());
        System.out.println("Artur account blocked: " + arturAccount.isBlocked());
        System.out.println();

        System.out.println("Deposit 1000 to Artur: " + arturAccount.deposit(1000));
        System.out.println("Artur account balance: " + arturAccount.getBalance());
        System.out.println();

        System.out.println("Withdraw 300 from Artur: " + arturAccount.withdraw(300));
        System.out.println("Artur account balance: " + arturAccount.getBalance());
        System.out.println();

        System.out.println("Withdraw 5000 from Artur: " + arturAccount.withdraw(5000));
        System.out.println("Artur account balance after failed withdraw: " + arturAccount.getBalance());
        System.out.println();

        System.out.println("Transfer 400 from Artur to Maria: " + arturAccount.transfer(mariaAccount, 400));
        System.out.println("Artur account balance: " + arturAccount.getBalance());
        System.out.println("Maria account balance: " + mariaAccount.getBalance());
        System.out.println();

        System.out.println("Transfer 1000 from Artur to Maria: " + arturAccount.transfer(mariaAccount, 1000));
        System.out.println("Artur account balance after failed transfer: " + arturAccount.getBalance());
        System.out.println("Maria account balance after failed transfer: " + mariaAccount.getBalance());
        System.out.println();

        arturAccount.blockAccount();

        System.out.println("Artur account blocked: " + arturAccount.isBlocked());
        System.out.println("Deposit 100 to blocked Artur account: " + arturAccount.deposit(100));
        System.out.println("Withdraw 100 from blocked Artur account: " + arturAccount.withdraw(100));
        System.out.println("Transfer 100 from blocked Artur account to Maria: " + arturAccount.transfer(mariaAccount, 100));
        System.out.println("Artur final balance: " + arturAccount.getBalance());
        System.out.println("Maria final balance: " + mariaAccount.getBalance());
    }
}

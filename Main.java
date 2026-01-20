class Account {
    public String name=" ";
    public String accont_name = " ";
    private float balance = 500;

    public Account (String name, String account_name , float balance){
        this.name = name;
        this.accont_name = account_name;
        try {
            this.balance = balance;
        } catch (Exception e){
            System.out.println("Your account must have 500");
        }
    }
    void show(){
        System.out.println("Name " + name);
        System.out.println("Account Name " + accont_name);
        System.out.println("Balance: " + balance);
    }
    void deposit (float amount){
        balance += amount;
    }
    void withdraw(float amount){
        if (amount<= balance){
            balance -= amount;
        }else {
            System.out.println("Insufficient balance");
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Account obj = null;
        try {
            obj = new Account("Galib","243762",400);
        } catch (Exception e){
            System.out.println("Your account must have 500");
        }
        finally {
            obj.show();
            obj.deposit(300);
            obj.show();
            obj.withdraw(200);
            obj.show();
        }
    }
}
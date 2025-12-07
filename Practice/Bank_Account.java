package Practice;
// A bank needs a secure system to manage customer accounts. Each account has an account number and a balance, which must remain private.
// The balance cannot be modified directly—money can only be added through valid deposits (amount > 0) or withdrawn if sufficient funds exist. The 
// system should also allow transferring money between accounts and printing a simple statement showing the account number and current balance.
//  Design a BankAccount class that follows these rules, then create accounts in the main program to perform deposits, withdrawals, transfers, 
//  and print statements after each operation. 
public class Bank_Account {
    public String name;
    private double AccountNo;
    private double balance;

    public Bank_Account(String name, double AccountNo, double balance){
        this.AccountNo = AccountNo;
        this.balance = balance;
        this.name = name;
    }
    public double getAccountNo(){
        return AccountNo;
    }
    public double getbalance(){
        return balance;
    }
    public void setAccountNo( double n){
        AccountNo  = n;
    }
    public void setBalance(double b){
        balance =b;
    }
    public void deposit(double amount){
        if(amount > 0){
            balance +=amount;
            System.out.println("Deposited:"+ amount+ "| New Balance:"+balance);
        }else{
            System.out.println("-------Invalid Deposit Amount!-----");
        }
    }
    public void Withdraw(double amount){
        if(balance >=amount && amount > 0){
            balance -= amount;
            System.out.println("WithDraw:"+ amount+" | New Balance:"+ balance);
        }else{
            System.out.println("-----Your balance is not suffient or your withdraw money more than your balance------");
        }
  } 
  public void transfer(Bank_Account receiver, double amount ){
    if(amount > 0 && amount <= balance){
        this.balance -= amount;
        receiver.balance += amount;
        System.out.println("Transfered:"+ amount + " from "+ this.name+ " to "+ receiver.name );
    }else{
        System.out.println("Transfered Failed! Check your Balance or amount");
    }
  }
  public void printStatement(){
    System.out.println("--------------------------------------");
    System.out.println("Account Holder:"+ name);
    System.out.println("Account No:"+ AccountNo);
    System.out.println("Current Balance:"+ balance);
    System.out.println("--------------------------------------");
  }

    public static void main(String[] args) {
        Bank_Account acc1 = new Bank_Account("Kausar Hayat", 1234910, 50000);
        Bank_Account acc2 = new Bank_Account("Mudassir", 3232556, 12000);
        acc1.printStatement();
        acc2.printStatement();

       acc1.deposit(30000);
       acc1.Withdraw(1200);
       acc1.transfer(acc2, 30000);
       acc1.printStatement();

       acc2.deposit(-23);
       acc2.Withdraw(1200);
       acc2.printStatement();
       acc2.transfer(acc1, 1000);
       acc1.printStatement();
       acc2.printStatement();
    }
}

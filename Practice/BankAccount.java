package Practice;
// Task 3 
// Class Name: BankAccount 
// 1. Data Members (Instance variables): 
// o accountNumber (int) – unique for each account, auto-assigned. 
// o owner (String) – account holder’s name. 
// o balance (double) – amount in the account. 
// 2. Static Member: 
// o count (int) – keeps track of how many accounts have been created. 
// 3. Constructors: 
// o Parameterized constructor to initialize owner and balance. 
// o Inside constructor → increment count and assign it to accountNumber. 
// 4. Methods: 
// o deposit(double amount) → add money to the account. 
// o withdraw(double amount) → subtract money only if balance is sufficient, 
// otherwise show “Transaction failed: Insufficient balance”. 
// o showDetails() → display account details (account number, owner, balance). 
// o showTotalAccounts() → static method that shows how many accounts have been created. 
// In main 
// 1. Create two accounts: 
// o Account 1: Owner = Ali, Balance = 5000 
// o Account 2: Owner = Aisha, Balance = 10000 
// 2. Perform transactions: 
// o Ali deposits 2000. 
// o Aisha withdraws 3000 (should succeed). 
// o Aisha tries to withdraw 8000 (should fail with error message). 
// 3. Display details of both accounts. 
// 4. Show total number of accounts created using the static method.
public class BankAccount {
    public int account_No;
    public String account_Holder;
    public double account_Amount;
    public static int count;
    public BankAccount(String account_Holder, double account_Amount){
        this.account_Holder = account_Holder;
        this.account_Amount = account_Amount;
        count++;
        this.account_No = count;
        }

        public void  deposite(double amount){
        account_Amount +=amount; 
        System.out.println(account_Holder+":Deposited "+ amount+ ". New Balance:"+ account_Amount);
        }

        public void withdraw(double amount){
            if (account_Amount >= amount){
                account_Amount -= amount;
                System.out.println(account_Holder+": withdrew "+ amount+ ". New Balance:"+ account_Amount);
            }
            else{
                System.out.println("Transaction failed:"+ account_Holder+ " :Insufficient balance");
            }

        }         
        public void AccountDetail(){
            System.out.println("Account Number:"+ account_No+ ", Account Owner Name:"+ account_Holder+ ", Account Balance:"+ account_Amount);
        }
        public static void showTotalAccounts(){
            System.out.println("Accounts created:"+ count);
        }
        public static void main(String[] args) {
            BankAccount c1 = new BankAccount("Ali", 5000 );
            BankAccount c2 = new BankAccount("Aisha", 10000);
            c1.deposite(2000);
            c2.withdraw(3000);
            c2.withdraw(8000);
            c1.AccountDetail();
            c2.AccountDetail();
            BankAccount.showTotalAccounts();
        }
    }


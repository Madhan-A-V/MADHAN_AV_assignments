class Account{
    private String accountNumber;
    private String name;
    private double balance;
    public Account(String accountNumber,String name,double balance){
        this.accountNumber=accountNumber;
        this.name=name;
        this.balance=balance;
    }
    public void deposit(double amount){
        balance+=amount;
        System.out.println("Amount Deposited: "+amount);
    }
    public void withdraw(double amount){
        if(amount<=balance){
            balance-=amount;
            System.out.println("Amount Withdrawn: "+amount);
        }else{
            System.out.println("Insufficient Balance!");
        }
    }
    public void checkBalance(){
        System.out.println("Current Balance:"+balance);
    }

    public static void main(String[] args){
        Account acc=new Account("12345","Mani",5000);
        acc.checkBalance();
        acc.deposit(2000);
        acc.checkBalance();
        acc.withdraw(3000);
        acc.checkBalance();
    }
}

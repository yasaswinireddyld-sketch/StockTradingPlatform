class User
{
    private int id;
    private String UserName;
    private double balance;
    User(int id,String UserName,double balance)
    {
        this.id=id;
        this.UserName=UserName;
        this.balance=balance;
    }
    public int getid()
    {
        return id;
    }
    public String getUserName()
    {
        return UserName;
    }
    public double getBalance()
    {
        return balance;
    }
    public void setid()
    {
        this.id=id;
    }
    public void setUserName()
    {
        this.UserName=UserName;
    }
    public void setbalance()
    {
        this.balance=balance;
    }
    public void addBalance(double amount)
    {
        if(amount>0)
        {
            balance=balance+amount;
            System.out.println("Amount Added SucessFully");
        }
        else
        {
            System.out.println("Invalid Amount");
        }
    }
    public boolean deductBalance(double amount)
    {
        if(amount>0 && amount<=balance)
        {
            balance=balance-amount;
            System.out.println("Payment Successful");
            return true;
        }
        else
        {
            System.out.println("Invalid Balance");
            return false;
        }
    }
    public void displayuserDetails()
    {
        System.out.println("User Id : "+id);
        System.out.println("User Name : "+UserName);
        System.out.println("Avalible Balance : "+balance);
    }

}
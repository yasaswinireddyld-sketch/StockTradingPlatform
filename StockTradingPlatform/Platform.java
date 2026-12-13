import java.util.ArrayList;
class Platform
{
    private User user;
    private Market market;
    private Portfolio portfolio;
    private ArrayList<Transaction> transactions;
    private int transactionCounter;
    public Platform(User user) {

        this.user = user;
        this.market = new Market();
        this.portfolio = new Portfolio();
        this.transactions = new ArrayList<>();
        this.transactionCounter = 1;
    }
     public void buyStock(String symbol, int quantity) 
     {

        Stock stock = market.findStock(symbol);
        if (stock == null || quantity <= 0) 
        {
            System.out.println("Invalid stock or quantity!");
            return;
        }
        double totalAmount = stock.getPrice() * quantity;
        if (user.getBalance() < totalAmount) 
        {
            System.out.println("Insufficient balance!");
            return;
        }
        if (user.deductBalance(totalAmount)) 
        {
            portfolio.addStock(stock, quantity);
            Transaction transaction = new Transaction(
                transactionCounter++,
                stock.getStockName(),
                stock.getSymbol(),
                "BUY",
                quantity,
                stock.getPrice()
            );
            transactions.add(transaction);
            System.out.println("Stock purchased successfully!");
        }
     }
     public void sellStock(String symbol, int quantity)
    {
        Stock stock = market.findStock(symbol);
        if (stock == null || quantity <= 0) 
        {
            System.out.println("Invalid stock or quantity!");
            return;
        }
        boolean removed = portfolio.removeStock(symbol, quantity);
        if (removed) 
        {
             double totalAmount = stock.getPrice() * quantity;
            user.addBalance(totalAmount);
            Transaction transaction = new Transaction(
                transactionCounter++,
                stock.getStockName(),
                stock.getSymbol(),
                "SELL",
                quantity,
                stock.getPrice()
            );
            transactions.add(transaction);
            System.out.println("Stock sold successfully!");
        }
    }
     public void viewMarket()
    {
        market.displayMarket();
    }
    public void viewPortfolio() 
    {
        portfolio.displayPortfolio();
        System.out.println("Total Portfolio Value: Rs. "
                + portfolio.getTotalValue());
    }
    public void viewBalance() 
    {
        System.out.println("Available Balance: Rs. "
                + user.getBalance());
    }
      public void viewTransactions()
    {
        if (transactions.isEmpty())
        {
            System.out.println("No transactions found!");
            return;
        }
        System.out.println("\n===== TRANSACTION HISTORY =====");
        for (Transaction transaction : transactions) 
        {
            transaction.displayTransaction();
        }
    }
}
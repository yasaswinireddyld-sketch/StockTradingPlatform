class Transaction
{
    private int transactionId;
    private String stockName;
    private String symbol;
    private String type;
    private int quantity;
    private double price;
    private double totalAmount;
    Transaction(int transactionId, String stockName,
                       String symbol, String type,
                       int quantity, double price)
    {
        this.transactionId = transactionId;
        this.stockName = stockName;
        this.symbol = symbol;
        this.type = type;
        this.quantity = quantity;
        this.price = price;
        this.totalAmount = quantity * price;
    }
     public int getTransactionId() 
    {
        return transactionId;
    }

    public String getStockName() 
    {
        return stockName;
    }

    public String getSymbol() 
    {
        return symbol;
    }

    public String getType() 
    {
        return type;
    }

    public int getQuantity() 
    {
        return quantity;
    }

    public double getPrice() 
    {
        return price;
    }

    public double getTotalAmount()
    {
        return totalAmount;
    }
    public void displayTransaction() 
    {

        System.out.println("Transaction ID : " + transactionId);
        System.out.println("Stock Name     : " + stockName);
        System.out.println("Symbol         : " + symbol);
        System.out.println("Type           : " + type);
        System.out.println("Quantity       : " + quantity);
        System.out.println("Price          : Rs. " + price);
        System.out.println("Total Amount   : Rs. " + totalAmount);

        System.out.println("-----------------------------");
    }
}
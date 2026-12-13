class Stock
{
    private String StockName;
    private String Symbol;
    private double price;
    Stock(String StockName,String Symbol,double price)
    {
        this.StockName=StockName;
        this.Symbol=Symbol;
        this.price=price;
    }
    public String getStockName()
    {
        return StockName;
    }
    public String getSymbol()
    {
        return Symbol;
    }
    public double getPrice()
    {
        return price;
    }
    public void setStockName()
    {
        this.StockName=StockName;
    }
    public void setSymbol()
    {
        this.Symbol=Symbol;
    }
    public void setprice()
    {
        this.price=price;
    }
    public void DisplayDetails()
    {
        System.out.println("StockName: "+StockName);
        System.out.println("Symbol: "+Symbol);
        System.out.println("Price: "+price);
    }
}
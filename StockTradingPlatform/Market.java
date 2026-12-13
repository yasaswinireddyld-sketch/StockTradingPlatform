import java.util.ArrayList;
class Market
{
    private ArrayList<Stock> stocks;
    public Market() 
    {

        stocks = new ArrayList<>();
        stocks.add(new Stock("Reliance", "REL", 1200));
        stocks.add(new Stock("TCS", "TCS", 3500));
        stocks.add(new Stock("Infosys", "INFY", 1500));
        stocks.add(new Stock("Wipro", "WIP", 600));
        stocks.add(new Stock("HDFC Bank", "HDFC", 1800));
    }
      public void addStock(Stock stock)
    {
        stocks.add(stock);
        System.out.println("Stock added successfully!");
    }
     public Stock findStock(String symbol) {

        for (Stock stock : stocks) {

            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }

        return null;
    }
     public void displayMarket()
    {

        System.out.println("\n========== STOCK MARKET ==========");

        System.out.printf("%-15s %-10s %-15s%n",
                "STOCK NAME", "SYMBOL", "PRICE");

        for (Stock stock : stocks) {

            System.out.printf("%-15s %-10s Rs. %-12.2f%n",
                    stock.getStockName(),
                    stock.getSymbol(),
                    stock.getPrice());
        }

        System.out.println("==================================");
    }
}
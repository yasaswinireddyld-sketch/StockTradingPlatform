import java.util.ArrayList;
import java.util.HashMap;
class Portfolio
{
    private ArrayList<Stock> stocks;
    private HashMap<String, Integer> quantities;
    Portfolio()
    {
        stocks=new ArrayList<>();
        quantities = new HashMap<>();
    }
    public void addStock(Stock stock,int quantity)
    {
        if(quantity<=0)
        {
            System.out.println("Invalid Quantitiy");
            return;
        }
        else
        {
            String symbol=stock.getSymbol();
            if(quantities.containsKey(symbol))
            {
                int oldQuantity=quantities.get(symbol);
             quantities.put(symbol, oldQuantity + quantity);
            }
            else
            {
            stocks.add(stock);
            quantities.put(symbol, quantity);
            }
            System.out.println("Stock added to portfolio!");
        }
    }
    public boolean removeStock(String symbol, int quantity)
    {

        if (quantity <= 0 || !quantities.containsKey(symbol)) {
            System.out.println("Invalid stock or quantity!");
            return false;
        }

        int oldQuantity = quantities.get(symbol);

        if (quantity > oldQuantity) {
            System.out.println("Not enough shares!");
            return false;
        }

        if (quantity == oldQuantity) {
            quantities.remove(symbol);
            stocks.removeIf(stock -> stock.getSymbol().equals(symbol));
        } else {
            quantities.put(symbol, oldQuantity - quantity);
        }

        System.out.println("Stock removed from portfolio!");
        return true;
    }
    public void displayPortfolio()
     {

        if (stocks.isEmpty()) {
            System.out.println("Your portfolio is empty!");
            return;
        }

        System.out.println("\n----- YOUR PORTFOLIO -----");

        for (Stock stock : stocks) {

            String symbol = stock.getSymbol();
            int quantity = quantities.get(symbol);

            System.out.println("Stock Name : " + stock.getStockName());
            System.out.println("Symbol     : " + symbol);
            System.out.println("Price      : Rs. " + stock.getPrice());
            System.out.println("Quantity   : " + quantity);
            System.out.println("Value      : Rs. "
                    + (stock.getPrice() * quantity));

            System.out.println("--------------------------");
        }
    }
     public double getTotalValue() 
     {

        double total = 0;

        for (Stock stock : stocks) {

            String symbol = stock.getSymbol();
            int quantity = quantities.get(symbol);

            total += stock.getPrice() * quantity;
        }

        return total;
    }
}



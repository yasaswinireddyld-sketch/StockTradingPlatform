import java.util.Scanner;
class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        User user = new User(101, "Yasaswini", 10000);
        Platform platform = new Platform(user);
        int choice;
         do 
         {
            System.out.println("\n================================");
            System.out.println("     STOCK TRADING PLATFORM");
            System.out.println("================================");
            System.out.println("1. View Market");
            System.out.println("2. Buy Stocks");
            System.out.println("3. Sell Stocks");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Balance");
            System.out.println("6. Transaction History");
            System.out.println("7. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) 
            {
                case 1:
                    platform.viewMarket();
                    break;
                case 2:
                    System.out.print("Enter stock symbol: ");
                    String buySymbol = sc.next();
                    System.out.print("Enter quantity: ");
                    int buyQuantity = sc.nextInt();
                    platform.buyStock(buySymbol, buyQuantity);
                    break;
                case 3:
                    System.out.print("Enter stock symbol: ");
                    String sellSymbol = sc.next();
                    System.out.print("Enter quantity: ");
                    int sellQuantity = sc.nextInt();
                    platform.sellStock(sellSymbol, sellQuantity);
                    break;
                case 4:
                    platform.viewPortfolio();
                    break;
                case 5:
                    platform.viewBalance();
                    break;
                case 6:
                    platform.viewTransactions();
                    break;
                case 7:
                    System.out.println("Thank you for using Stock Trading Platform!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 7);

        sc.close();
    }
}


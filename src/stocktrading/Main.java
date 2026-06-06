package stocktrading;

import java.util.HashMap;
import java.util.Scanner;

/**
 * =========================================================
 * CLASS: Main
 * =========================================================
 * PURPOSE: Entry point of the Stock Trading Platform.
 * Manages the main menu, login/register flow, and trading menu.
 *
 * APPLICATION FLOW:
 *   1. Load saved data from files
 *   2. Show main menu: Login / Register / Exit
 *   3. After login, show trading menu
 *   4. On exit, save all data
 *
 * OOP CONCEPTS USED:
 *   - HashMap: stores all users by username
 *   - Scanner: reads user input from console
 *   - Object interaction: Main coordinates all other classes
 * =========================================================
 */
public class Main {

    // -------------------------------------------------------
    // APPLICATION STATE
    // -------------------------------------------------------
    private static HashMap<String, User> users  = new HashMap<>();
    private static Market                market = new Market();
    private static Scanner               scanner = new Scanner(System.in);
    private static User                  currentUser = null;

    // -------------------------------------------------------
    // ENTRY POINT
    // -------------------------------------------------------
    public static void main(String[] args) {

        printBanner();

        // Load any previously saved user data from files
        users = FileManager.loadUsers();
        for (User user : users.values()) {
            FileManager.loadPortfolio(user);
        }

        // Show the main login/register menu
        showMainMenu();
    }

    // =========================================================
    // MAIN MENU — Login / Register / Exit
    // =========================================================
    private static void showMainMenu() {
        while (true) {
            System.out.println("\n  ╔═══════════════════════════════╗");
            System.out.println("  ║      MAIN MENU                ║");
            System.out.println("  ╠═══════════════════════════════╣");
            System.out.println("  ║  1. Login                     ║");
            System.out.println("  ║  2. Register New Account      ║");
            System.out.println("  ║  3. Exit                      ║");
            System.out.println("  ╚═══════════════════════════════╝");
            System.out.print("  Enter choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": login();    break;
                case "2": register(); break;
                case "3":
                    FileManager.saveAll(users);
                    System.out.println("\n  Goodbye! Happy Trading! 📈\n");
                    System.exit(0);
                default:
                    System.out.println("  [Invalid] Please enter 1, 2, or 3.");
            }
        }
    }

    // =========================================================
    // LOGIN
    // =========================================================
    private static void login() {
        System.out.println("\n  --- LOGIN ---");
        System.out.print("  Username: ");
        String username = scanner.nextLine().trim();

        System.out.print("  Password: ");
        String password = scanner.nextLine().trim();

        // Check if user exists
        if (!users.containsKey(username)) {
            System.out.println("  [ERROR] Username not found. Please register first.");
            return;
        }

        User user = users.get(username);

        // Check password
        if (!user.checkPassword(password)) {
            System.out.println("  [ERROR] Incorrect password.");
            return;
        }

        currentUser = user;
        System.out.println("\n  ✔ Welcome back, " + username + "!");
        showTradingMenu();
    }

    // =========================================================
    // REGISTER
    // =========================================================
    private static void register() {
        System.out.println("\n  --- REGISTER NEW ACCOUNT ---");
        System.out.print("  Choose a username: ");
        String username = scanner.nextLine().trim();

        // Validate username
        if (username.isEmpty()) {
            System.out.println("  [ERROR] Username cannot be empty.");
            return;
        }

        if (users.containsKey(username)) {
            System.out.println("  [ERROR] Username already taken. Try another.");
            return;
        }

        System.out.print("  Choose a password: ");
        String password = scanner.nextLine().trim();

        if (password.isEmpty()) {
            System.out.println("  [ERROR] Password cannot be empty.");
            return;
        }

        // Create new user with starting cash
        User newUser = new User(username, password);
        users.put(username, newUser);

        System.out.printf("  ✔ Account created! Welcome, %s! Starting balance: Rs.%.2f%n",
                username, User.STARTING_CASH);

        currentUser = newUser;
        showTradingMenu();
    }

    // =========================================================
    // TRADING MENU — shown after login
    // =========================================================
    private static void showTradingMenu() {
        while (true) {
            // Simulate a small price update each menu cycle
            market.simulatePriceUpdate();

            System.out.println("\n  ╔══════════════════════════════════════╗");
            System.out.printf ("  ║  👤 %s  |  💰 Rs.%.2f%n",
                    currentUser.getUsername(), currentUser.getCashBalance());
            System.out.println("  ╠══════════════════════════════════════╣");
            System.out.println("  ║  TRADING MENU                        ║");
            System.out.println("  ╠══════════════════════════════════════╣");
            System.out.println("  ║  1.  View Stock Market               ║");
            System.out.println("  ║  2.  Search Stock by Symbol          ║");
            System.out.println("  ║  3.  Buy Stocks                      ║");
            System.out.println("  ║  4.  Sell Stocks                     ║");
            System.out.println("  ║  5.  View My Portfolio               ║");
            System.out.println("  ║  6.  Transaction History             ║");
            System.out.println("  ║  7.  Account Summary                 ║");
            System.out.println("  ║  8.  Save My Data                    ║");
            System.out.println("  ║  9.  Logout                          ║");
            System.out.println("  ╚══════════════════════════════════════╝");
            System.out.print("  Enter choice: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": viewMarket();          break;
                case "2": searchStock();         break;
                case "3": buyStock();            break;
                case "4": sellStock();           break;
                case "5": viewPortfolio();       break;
                case "6": viewTransactions();    break;
                case "7": viewAccountSummary();  break;
                case "8": saveData();            break;
                case "9": logout();              return; // exit trading loop
                default:
                    System.out.println("  [Invalid] Enter a number from 1 to 9.");
            }
        }
    }

    // =========================================================
    // TRADING MENU ACTIONS
    // =========================================================

    /** Option 1: Display full stock market */
    private static void viewMarket() {
        market.displayMarket();
    }

    /** Option 2: Search for a specific stock */
    private static void searchStock() {
        System.out.print("\n  Enter stock symbol to search (e.g., NABIL): ");
        String symbol = scanner.nextLine().trim().toUpperCase();
        market.searchAndDisplay(symbol);
    }

    /** Option 3: Buy shares of a stock */
    private static void buyStock() {
        System.out.println("\n  --- BUY STOCKS ---");
        market.displayMarket();

        System.out.print("\n  Enter stock symbol to buy: ");
        String symbol = scanner.nextLine().trim().toUpperCase();

        // Validate stock exists
        Stock stock = market.getStock(symbol);
        if (stock == null) {
            System.out.println("  [ERROR] Stock '" + symbol + "' not found in market.");
            return;
        }

        System.out.printf("  Current price of %s: Rs.%.2f%n", symbol, stock.getPrice());
        System.out.printf("  Your cash balance : Rs.%.2f%n", currentUser.getCashBalance());

        System.out.print("  Enter quantity to buy: ");
        int quantity = readPositiveInt();
        if (quantity <= 0) return;

        // Calculate cost and confirm
        double totalCost = stock.getPrice() * quantity;
        System.out.printf("  Total cost: %d x Rs.%.2f = Rs.%.2f%n",
                quantity, stock.getPrice(), totalCost);
        System.out.print("  Confirm purchase? (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (confirm.equals("yes") || confirm.equals("y")) {
            currentUser.buyStock(stock, quantity);
        } else {
            System.out.println("  Purchase cancelled.");
        }
    }

    /** Option 4: Sell shares of a stock */
    private static void sellStock() {
        System.out.println("\n  --- SELL STOCKS ---");

        Portfolio portfolio = currentUser.getPortfolio();
        if (portfolio.getHoldings().isEmpty()) {
            System.out.println("  You have no stocks to sell!");
            return;
        }

        System.out.println("  Your current holdings:");
        portfolio.displayHoldings(market);

        System.out.print("\n  Enter stock symbol to sell: ");
        String symbol = scanner.nextLine().trim().toUpperCase();

        // Validate stock exists in market
        Stock stock = market.getStock(symbol);
        if (stock == null) {
            System.out.println("  [ERROR] Stock '" + symbol + "' not found.");
            return;
        }

        // Validate user owns this stock
        if (!portfolio.ownsStock(symbol)) {
            System.out.println("  [ERROR] You don't own any shares of " + symbol + ".");
            return;
        }

        int ownedQty = portfolio.getSharesOwned(symbol);
        System.out.printf("  You own: %d shares | Current price: Rs.%.2f%n",
                ownedQty, stock.getPrice());

        System.out.print("  Enter quantity to sell: ");
        int quantity = readPositiveInt();
        if (quantity <= 0) return;

        double proceeds = stock.getPrice() * quantity;
        System.out.printf("  Proceeds: %d x Rs.%.2f = Rs.%.2f%n",
                quantity, stock.getPrice(), proceeds);
        System.out.print("  Confirm sale? (yes/no): ");
        String confirm = scanner.nextLine().trim().toLowerCase();

        if (confirm.equals("yes") || confirm.equals("y")) {
            currentUser.sellStock(stock, quantity);
        } else {
            System.out.println("  Sale cancelled.");
        }
    }

    /** Option 5: View portfolio holdings */
    private static void viewPortfolio() {
        System.out.println("\n  --- YOUR PORTFOLIO ---");
        currentUser.getPortfolio().displayHoldings(market);

        double totalValue = currentUser.getPortfolio().getTotalValue(market);
        double totalPL    = currentUser.getPortfolio().getTotalProfitLoss(market);
        String sign       = (totalPL >= 0) ? "+" : "";

        System.out.printf("%n  Portfolio Total Value : Rs.%.2f%n", totalValue);
        System.out.printf("  Total Profit/Loss     : %sRs.%.2f%n", sign, totalPL);
    }

    /** Option 6: View transaction history */
    private static void viewTransactions() {
        System.out.println("\n  --- TRANSACTION HISTORY ---");
        currentUser.getPortfolio().displayTransactionHistory();
    }

    /** Option 7: Account summary */
    private static void viewAccountSummary() {
        System.out.println("\n  --- ACCOUNT SUMMARY ---");
        currentUser.displayAccountSummary(market);
    }

    /** Option 8: Save data manually */
    private static void saveData() {
        FileManager.saveAll(users);
    }

    /** Option 9: Logout */
    private static void logout() {
        // Auto-save on logout
        FileManager.savePortfolio(currentUser);
        FileManager.saveUsers(users);
        System.out.println("\n  Logged out. See you again, " + currentUser.getUsername() + "! 👋");
        currentUser = null;
    }

    // =========================================================
    // UTILITY METHODS
    // =========================================================

    /**
     * Reads a positive integer from the user.
     * Handles invalid (non-numeric) input gracefully.
     */
    private static int readPositiveInt() {
        try {
            int value = Integer.parseInt(scanner.nextLine().trim());
            if (value <= 0) {
                System.out.println("  [ERROR] Please enter a number greater than 0.");
                return -1;
            }
            return value;
        } catch (NumberFormatException e) {
            System.out.println("  [ERROR] Invalid input. Please enter a whole number.");
            return -1;
        }
    }

    /**
     * Prints the application banner at startup.
     */
    private static void printBanner() {
        System.out.println();
        System.out.println("  ███████╗████████╗ ██████╗  ██████╗██╗  ██╗");
        System.out.println("  ██╔════╝╚══██╔══╝██╔═══██╗██╔════╝██║ ██╔╝");
        System.out.println("  ███████╗   ██║   ██║   ██║██║     █████╔╝ ");
        System.out.println("  ╚════██║   ██║   ██║   ██║██║     ██╔═██╗ ");
        System.out.println("  ███████║   ██║   ╚██████╔╝╚██████╗██║  ██╗");
        System.out.println("  ╚══════╝   ╚═╝    ╚═════╝  ╚═════╝╚═╝  ╚═╝");
        System.out.println();
        System.out.println("       📈  Stock Trading Platform v1.0  📉");
        System.out.println("       Built with Java OOP | Console Edition");
        System.out.println("  ─────────────────────────────────────────────");
    }
}

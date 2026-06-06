package stocktrading;

/**
 * =========================================================
 * CLASS: User
 * =========================================================
 * PURPOSE: Represents a trader/investor on the platform.
 * Each user has a name, password, cash balance, and portfolio.
 *
 * OOP CONCEPTS USED:
 *   - Encapsulation: private fields
 *   - Composition: User HAS-A Portfolio (object inside object)
 *   - Constructor: initializes user with starting cash
 *   - Methods: deposit, withdraw, buy stock, sell stock
 * =========================================================
 */
public class User {

    // -------------------------------------------------------
    // FIELDS
    // -------------------------------------------------------
    private String    username;
    private String    password;
    private double    cashBalance;    // available cash to spend
    private Portfolio portfolio;      // this user's stock holdings

    // Starting cash every new user gets
    public static final double STARTING_CASH = 10000.00;

    // -------------------------------------------------------
    // CONSTRUCTOR — for a brand-new user
    // -------------------------------------------------------
    public User(String username, String password) {
        this.username    = username;
        this.password    = password;
        this.cashBalance = STARTING_CASH;
        this.portfolio   = new Portfolio();
    }

    // -------------------------------------------------------
    // CONSTRUCTOR — for loading an existing user from file
    // -------------------------------------------------------
    public User(String username, String password, double cashBalance) {
        this.username    = username;
        this.password    = password;
        this.cashBalance = cashBalance;
        this.portfolio   = new Portfolio();
    }

    // -------------------------------------------------------
    // AUTHENTICATION
    // -------------------------------------------------------

    /**
     * Checks if the entered password matches the stored one.
     */
    public boolean checkPassword(String enteredPassword) {
        return this.password.equals(enteredPassword);
    }

    // -------------------------------------------------------
    // FINANCIAL OPERATIONS
    // -------------------------------------------------------

    /**
     * Deducts cash when buying stocks.
     * Returns false if balance is insufficient (prevents negative balance).
     *
     * @param amount Amount to deduct
     * @return true if successful, false if not enough cash
     */
    public boolean deductCash(double amount) {
        if (amount > cashBalance) {
            System.out.printf("  [ERROR] Insufficient funds. You need $%.2f but only have $%.2f%n",
                    amount, cashBalance);
            return false;
        }
        cashBalance -= amount;
        return true;
    }

    /**
     * Adds cash when selling stocks or depositing money.
     */
    public void addCash(double amount) {
        cashBalance += amount;
    }

    // -------------------------------------------------------
    // STOCK TRADING ACTIONS
    // These methods coordinate between cash balance and portfolio
    // -------------------------------------------------------

    /**
     * Attempts to buy a given quantity of a stock.
     *
     * @param stock    The Stock object to buy
     * @param quantity Number of shares to buy
     * @return true if purchase was successful
     */
    public boolean buyStock(Stock stock, int quantity) {
        double totalCost = stock.getPrice() * quantity;

        // Step 1: Check & deduct cash
        if (!deductCash(totalCost)) {
            return false;
        }

        // Step 2: Add to portfolio
        portfolio.buy(stock.getSymbol(), quantity, stock.getPrice());

        System.out.printf("  ✔ Bought %d shares of %s at $%.2f each. Total: $%.2f%n",
                quantity, stock.getSymbol(), stock.getPrice(), totalCost);
        System.out.printf("  Remaining cash: $%.2f%n", cashBalance);
        return true;
    }

    /**
     * Attempts to sell a given quantity of a stock.
     *
     * @param stock    The Stock object to sell
     * @param quantity Number of shares to sell
     * @return true if sale was successful
     */
    public boolean sellStock(Stock stock, int quantity) {
        // Step 1: Try to remove from portfolio (checks if enough shares owned)
        boolean sold = portfolio.sell(stock.getSymbol(), quantity, stock.getPrice());

        if (sold) {
            double proceeds = stock.getPrice() * quantity;
            addCash(proceeds); // Add sale proceeds to cash balance

            System.out.printf("  ✔ Sold %d shares of %s at $%.2f each. Proceeds: $%.2f%n",
                    quantity, stock.getSymbol(), stock.getPrice(), proceeds);
            System.out.printf("  Updated cash: $%.2f%n", cashBalance);
        }
        return sold;
    }

    // -------------------------------------------------------
    // DISPLAY METHOD
    // -------------------------------------------------------

    /**
     * Shows account summary: username, cash, portfolio value.
     */
    public void displayAccountSummary(Market market) {
        double portfolioValue = portfolio.getTotalValue(market);
        double totalPL        = portfolio.getTotalProfitLoss(market);
        double netWorth       = cashBalance + portfolioValue;
        String plSign         = (totalPL >= 0) ? "+" : "";

        System.out.println("  ╔══════════════════════════════════╗");
        System.out.printf ("  ║  User       : %-18s ║%n", username);
        System.out.printf ("  ║  Cash       : $%-17.2f ║%n", cashBalance);
        System.out.printf ("  ║  Portfolio  : $%-17.2f ║%n", portfolioValue);
        System.out.printf ("  ║  Net Worth  : $%-17.2f ║%n", netWorth);
        System.out.printf ("  ║  Total P&L  : %s$%-16.2f ║%n", plSign, totalPL);
        System.out.println("  ╚══════════════════════════════════╝");
    }

    // -------------------------------------------------------
    // GETTERS & SETTERS
    // -------------------------------------------------------
    public String    getUsername()    { return username; }
    public String    getPassword()    { return password; }
    public double    getCashBalance() { return cashBalance; }
    public Portfolio getPortfolio()   { return portfolio; }

    public void setCashBalance(double cashBalance) {
        this.cashBalance = cashBalance;
    }
}

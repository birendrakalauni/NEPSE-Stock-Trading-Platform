package stocktrading;

import java.util.ArrayList;
import java.util.HashMap;

/**
 * =========================================================
 * CLASS: Portfolio
 * =========================================================
 * PURPOSE: Manages a user's stock holdings and trade history.
 *
 * OOP CONCEPTS USED:
 *   - Encapsulation: private data, public methods
 *   - ArrayList: stores list of Transaction objects
 *   - HashMap: maps stock symbol → quantity owned
 *              maps stock symbol → average buy price (for P&L)
 *   - Methods: buy, sell, getValue, getProfitLoss, etc.
 * =========================================================
 */
public class Portfolio {

    // -------------------------------------------------------
    // FIELDS
    // -------------------------------------------------------

    // Maps "AAPL" → 10 (owns 10 shares of Apple)
    private HashMap<String, Integer> holdings;

    // Maps "AAPL" → 170.00 (average price paid per share)
    private HashMap<String, Double> averageBuyPrice;

    // List of all buy/sell transactions ever made
    private ArrayList<Transaction> transactionHistory;

    // -------------------------------------------------------
    // CONSTRUCTOR
    // -------------------------------------------------------
    public Portfolio() {
        holdings         = new HashMap<>();
        averageBuyPrice  = new HashMap<>();
        transactionHistory = new ArrayList<>();
    }

    // -------------------------------------------------------
    // BUY METHOD
    // Adds shares to holdings and records transaction
    // -------------------------------------------------------

    /**
     * Records a stock purchase in the portfolio.
     *
     * @param symbol   Stock symbol (e.g., "AAPL")
     * @param quantity Number of shares bought
     * @param price    Price per share at time of purchase
     */
    public void buy(String symbol, int quantity, double price) {

        // If already holding this stock, update average buy price
        if (holdings.containsKey(symbol)) {
            int currentQty   = holdings.get(symbol);
            double currentAvg = averageBuyPrice.get(symbol);

            // Weighted average formula:
            // newAvg = (oldQty * oldAvg + newQty * newPrice) / (oldQty + newQty)
            double newAvg = ((currentQty * currentAvg) + (quantity * price))
                            / (currentQty + quantity);

            holdings.put(symbol, currentQty + quantity);
            averageBuyPrice.put(symbol, newAvg);

        } else {
            // First time buying this stock
            holdings.put(symbol, quantity);
            averageBuyPrice.put(symbol, price);
        }

        // Record this transaction in history
        Transaction t = new Transaction(Transaction.BUY, symbol, quantity, price);
        transactionHistory.add(t);
    }

    // -------------------------------------------------------
    // SELL METHOD
    // Removes shares from holdings and records transaction
    // -------------------------------------------------------

    /**
     * Records a stock sale in the portfolio.
     *
     * @param symbol   Stock symbol
     * @param quantity Number of shares to sell
     * @param price    Current market price per share
     * @return true if sale was successful, false if not enough shares
     */
    public boolean sell(String symbol, int quantity, double price) {

        // Check 1: Does user own this stock at all?
        if (!holdings.containsKey(symbol)) {
            System.out.println("  [ERROR] You don't own any shares of " + symbol);
            return false;
        }

        int ownedQty = holdings.get(symbol);

        // Check 2: Does user own enough shares?
        if (ownedQty < quantity) {
            System.out.println("  [ERROR] You only own " + ownedQty + " shares of " + symbol
                               + ". Cannot sell " + quantity + ".");
            return false;
        }

        // All checks passed — proceed with sale
        int remaining = ownedQty - quantity;

        if (remaining == 0) {
            // Sold all shares — remove from holdings entirely
            holdings.remove(symbol);
            averageBuyPrice.remove(symbol);
        } else {
            // Update remaining quantity (average price doesn't change on sell)
            holdings.put(symbol, remaining);
        }

        // Record this transaction in history
        Transaction t = new Transaction(Transaction.SELL, symbol, quantity, price);
        transactionHistory.add(t);
        return true;
    }

    // -------------------------------------------------------
    // QUERY METHODS
    // -------------------------------------------------------

    /**
     * Returns how many shares of a stock the user owns.
     */
    public int getSharesOwned(String symbol) {
        return holdings.getOrDefault(symbol, 0);
    }

    /**
     * Returns the average price paid per share for a stock.
     */
    public double getAverageBuyPrice(String symbol) {
        return averageBuyPrice.getOrDefault(symbol, 0.0);
    }

    /**
     * Checks if user owns at least one share of a given stock.
     */
    public boolean ownsStock(String symbol) {
        return holdings.containsKey(symbol) && holdings.get(symbol) > 0;
    }

    /**
     * Returns total current market value of all holdings.
     * Requires the Market to look up current prices.
     *
     * @param market The Market object to get current prices from
     */
    public double getTotalValue(Market market) {
        double total = 0;
        for (String symbol : holdings.keySet()) {
            Stock stock = market.getStock(symbol);
            if (stock != null) {
                total += holdings.get(symbol) * stock.getPrice();
            }
        }
        return total;
    }

    /**
     * Calculates total profit or loss across all current holdings.
     * P&L = (currentPrice - avgBuyPrice) * shares
     *
     * @param market The Market object to get current prices from
     */
    public double getTotalProfitLoss(Market market) {
        double totalPL = 0;
        for (String symbol : holdings.keySet()) {
            Stock stock = market.getStock(symbol);
            if (stock != null) {
                double currentPrice = stock.getPrice();
                double avgPrice     = averageBuyPrice.get(symbol);
                int    qty          = holdings.get(symbol);
                totalPL += (currentPrice - avgPrice) * qty;
            }
        }
        return totalPL;
    }

    // -------------------------------------------------------
    // DISPLAY METHODS
    // -------------------------------------------------------

    /**
     * Prints the current portfolio holdings in a table.
     */
    public void displayHoldings(Market market) {
        if (holdings.isEmpty()) {
            System.out.println("  Your portfolio is empty. Buy some stocks first!");
            return;
        }

        System.out.println("  +---------+-------+------------+------------+------------+");
        System.out.println("  | Symbol  | Qty   | Avg Price  | Curr Price | P&L        |");
        System.out.println("  +---------+-------+------------+------------+------------+");

        for (String symbol : holdings.keySet()) {
            int    qty          = holdings.get(symbol);
            double avgPrice     = averageBuyPrice.get(symbol);
            Stock  stock        = market.getStock(symbol);
            double currentPrice = (stock != null) ? stock.getPrice() : avgPrice;
            double pl           = (currentPrice - avgPrice) * qty;
            String plSign       = (pl >= 0) ? "+" : "";

            System.out.printf("  | %-7s | %-5d | $%9.2f | $%9.2f | %s$%.2f%n",
                    symbol, qty, avgPrice, currentPrice, plSign, pl);
        }

        System.out.println("  +---------+-------+------------+------------+------------+");
    }

    /**
     * Prints the full transaction history.
     */
    public void displayTransactionHistory() {
        if (transactionHistory.isEmpty()) {
            System.out.println("  No transactions yet.");
            return;
        }

        System.out.println("  --- Transaction History ---");
        for (int i = 0; i < transactionHistory.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + transactionHistory.get(i));
        }
    }

    // -------------------------------------------------------
    // GETTERS (used by FileManager for saving)
    // -------------------------------------------------------

    public HashMap<String, Integer> getHoldings() {
        return holdings;
    }

    public HashMap<String, Double> getAverageBuyPrices() {
        return averageBuyPrice;
    }

    public ArrayList<Transaction> getTransactionHistory() {
        return transactionHistory;
    }

    /**
     * Adds a Transaction directly (used when loading from file).
     */
    public void addTransactionDirectly(Transaction t) {
        transactionHistory.add(t);
    }

    /**
     * Sets holdings directly (used when loading from file).
     */
    public void setHolding(String symbol, int qty, double avgPrice) {
        holdings.put(symbol, qty);
        averageBuyPrice.put(symbol, avgPrice);
    }
}

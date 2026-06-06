package stocktrading;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * =========================================================
 * CLASS: Transaction
 * =========================================================
 * PURPOSE: Records a single buy or sell event.
 * Every time a user buys or sells a stock, a Transaction
 * object is created and stored in history.
 *
 * OOP CONCEPTS USED:
 *   - Encapsulation: private fields, public getters
 *   - Immutability: no setters — a transaction never changes
 *   - Constructor: captures all trade details at creation time
 * =========================================================
 */
public class Transaction {

    // -------------------------------------------------------
    // CONSTANTS — fixed values that don't change
    // -------------------------------------------------------
    public static final String BUY  = "BUY";
    public static final String SELL = "SELL";

    // -------------------------------------------------------
    // FIELDS
    // -------------------------------------------------------
    private String type;          // "BUY" or "SELL"
    private String stockSymbol;   // which stock
    private int    quantity;      // how many shares
    private double pricePerShare; // price at time of trade
    private double totalAmount;   // quantity * pricePerShare
    private String timestamp;     // when the trade happened

    // -------------------------------------------------------
    // CONSTRUCTOR
    // -------------------------------------------------------
    public Transaction(String type, String stockSymbol, int quantity, double pricePerShare) {
        this.type          = type;
        this.stockSymbol   = stockSymbol;
        this.quantity      = quantity;
        this.pricePerShare = pricePerShare;
        this.totalAmount   = quantity * pricePerShare;

        // Automatically record the current date and time
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        this.timestamp = LocalDateTime.now().format(formatter);
    }

    // -------------------------------------------------------
    // CONSTRUCTOR for loading from file (includes saved timestamp)
    // -------------------------------------------------------
    public Transaction(String type, String stockSymbol, int quantity,
                       double pricePerShare, String timestamp) {
        this.type          = type;
        this.stockSymbol   = stockSymbol;
        this.quantity      = quantity;
        this.pricePerShare = pricePerShare;
        this.totalAmount   = quantity * pricePerShare;
        this.timestamp     = timestamp;
    }

    // -------------------------------------------------------
    // GETTERS
    // -------------------------------------------------------
    public String getType()          { return type; }
    public String getStockSymbol()   { return stockSymbol; }
    public int    getQuantity()      { return quantity; }
    public double getPricePerShare() { return pricePerShare; }
    public double getTotalAmount()   { return totalAmount; }
    public String getTimestamp()     { return timestamp; }

    // -------------------------------------------------------
    // toString — used for displaying transaction history
    // -------------------------------------------------------
    @Override
    public String toString() {
        return String.format("[%s] %s | %s x%d @ $%.2f = $%.2f",
                timestamp, type, stockSymbol, quantity, pricePerShare, totalAmount);
    }

    /**
     * Converts transaction to a CSV line for file saving.
     * Format: TYPE,SYMBOL,QUANTITY,PRICE,TIMESTAMP
     */
    public String toCsvLine() {
        return type + "," + stockSymbol + "," + quantity + ","
                + pricePerShare + "," + timestamp;
    }

    /**
     * Creates a Transaction object from a CSV line (for file loading).
     */
    public static Transaction fromCsvLine(String csvLine) {
        String[] parts = csvLine.split(",");
        // parts[0]=type, [1]=symbol, [2]=qty, [3]=price, [4]=timestamp
        return new Transaction(
                parts[0],
                parts[1],
                Integer.parseInt(parts[2]),
                Double.parseDouble(parts[3]),
                parts[4]
        );
    }
}

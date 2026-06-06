// package stocktrading;

// /**
//  * =========================================================
//  * CLASS: Stock
//  * =========================================================
//  * PURPOSE: Represents a single stock in the stock market.
//  *
//  * OOP CONCEPTS USED:
//  *   - Encapsulation: All fields are private, accessed via getters/setters
//  *   - Constructor: Initializes stock with symbol, name, and price
//  *
//  * EXAMPLE: Stock apple = new Stock("AAPL", "Apple Inc.", 175.50);
//  * =========================================================
//  */
// public class Stock {

//     // -------------------------------------------------------
//     // FIELDS (private = encapsulation)
//     // -------------------------------------------------------
//     private String symbol;      // e.g., "AAPL"
//     private String companyName; // e.g., "Apple Inc."
//     private double price;       // current price per share
//     private double previousPrice; // price before last update (for % change)

//     // -------------------------------------------------------
//     // CONSTRUCTOR
//     // A constructor is a special method called when creating an object.
//     // It sets the initial values of the object's fields.
//     // -------------------------------------------------------
//     public Stock(String symbol, String companyName, double price) {
//         this.symbol = symbol;
//         this.companyName = companyName;
//         this.price = price;
//         this.previousPrice = price; // at start, previous == current
//     }

//     // -------------------------------------------------------
//     // GETTERS — allow reading private fields from outside
//     // -------------------------------------------------------
//     public String getSymbol() {
//         return symbol;
//     }

//     public String getCompanyName() {
//         return companyName;
//     }

//     public double getPrice() {
//         return price;
//     }

//     public double getPreviousPrice() {
//         return previousPrice;
//     }

//     // -------------------------------------------------------
//     // SETTER — allow updating the price
//     // -------------------------------------------------------
//     public void setPrice(double newPrice) {
//         this.previousPrice = this.price; // save old price before updating
//         this.price = newPrice;
//     }

//     // -------------------------------------------------------
//     // UTILITY METHODS
//     // -------------------------------------------------------

//     /**
//      * Calculates the percentage change from previous price.
//      * Formula: ((current - previous) / previous) * 100
//      */
//     public double getPriceChangePercent() {
//         if (previousPrice == 0) return 0;
//         return ((price - previousPrice) / previousPrice) * 100;
//     }

//     /**
//      * Returns a nicely formatted string showing stock info.
//      * Used when displaying the stock market table.
//      */
//     @Override
//     public String toString() {
//         double change = getPriceChangePercent();
//         String arrow = (change >= 0) ? "▲" : "▼";
//         return String.format("%-6s | %-22s | $%8.2f | %s %.2f%%",
//                 symbol, companyName, price, arrow, Math.abs(change));
//     }
// }
package stocktrading;

/**
 * =========================================================
 * CLASS: Stock
 * =========================================================
 * PURPOSE:
 * Represents a single stock listed in NEPSE.
 *
 * FEATURES:
 * - Stock Symbol
 * - Company Name
 * - Sector
 * - Current Price
 * - Previous Price
 * - Price Change Percentage
 * =========================================================
 */

public class Stock {

    // -------------------------------------------------------
    // FIELDS
    // -------------------------------------------------------

    private String symbol;
    private String companyName;
    private String sector;

    private double price;
    private double previousPrice;

    // -------------------------------------------------------
    // CONSTRUCTOR
    // -------------------------------------------------------

    public Stock(String symbol,
                 String companyName,
                 String sector,
                 double price) {

        this.symbol = symbol;
        this.companyName = companyName;
        this.sector = sector;

        this.price = price;
        this.previousPrice = price;
    }

    // -------------------------------------------------------
    // GETTERS
    // -------------------------------------------------------

    public String getSymbol() {
        return symbol;
    }

    public String getCompanyName() {
        return companyName;
    }

    public String getSector() {
        return sector;
    }

    public double getPrice() {
        return price;
    }

    public double getPreviousPrice() {
        return previousPrice;
    }

    // -------------------------------------------------------
    // SETTERS
    // -------------------------------------------------------

    public void setPrice(double newPrice) {
        this.previousPrice = this.price;
        this.price = newPrice;
    }

    // -------------------------------------------------------
    // BUSINESS METHODS
    // -------------------------------------------------------

    public double getPriceChangePercent() {

        if (previousPrice == 0) {
            return 0;
        }

        return ((price - previousPrice)
                / previousPrice) * 100;
    }

    // -------------------------------------------------------
    // DISPLAY METHOD
    // -------------------------------------------------------

    @Override
    public String toString() {

        double change = getPriceChangePercent();

        String arrow =
                (change >= 0)
                        ? "▲"
                        : "▼";

        return String.format(
                "%-6s | %-25s | %-18s | Rs.%8.2f | %s %.2f%%",
                symbol,
                companyName,
                sector,
                price,
                arrow,
                Math.abs(change)
        );
    }
}
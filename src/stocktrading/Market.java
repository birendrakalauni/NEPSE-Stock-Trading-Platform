// package stocktrading;

// import java.util.ArrayList;
// import java.util.HashMap;
// import java.util.Random;

// /**
//  * =========================================================
//  * CLASS: Market
//  * =========================================================
//  * PURPOSE: Represents the entire stock market.
//  * Holds all available stocks, displays market data,
//  * and simulates random price fluctuations.
//  *
//  * OOP CONCEPTS USED:
//  *   - ArrayList: ordered list of all Stock objects
//  *   - HashMap: quick lookup by symbol (O(1) time)
//  *   - Static initializer: populates stocks at startup
//  *   - Random: simulates real market volatility
//  * =========================================================
//  */
// public class Market {

//     // -------------------------------------------------------
//     // FIELDS
//     // -------------------------------------------------------

//     // Ordered list for displaying market table
//     private ArrayList<Stock> stockList;

//     // Fast lookup: "AAPL" → Stock object
//     private HashMap<String, Stock> stockMap;

//     // For generating random price movements
//     private Random random;

//     // -------------------------------------------------------
//     // CONSTRUCTOR — initializes the market with default stocks
//     // -------------------------------------------------------
//     public Market() {
//         stockList = new ArrayList<>();
//         stockMap  = new HashMap<>();
//         random    = new Random();

//         // Populate the market with real-world inspired stocks
//         initializeStocks();
//     }

//     // -------------------------------------------------------
//     // INITIALIZE STOCKS
//     // Adds default stocks to the market
//     // -------------------------------------------------------
//     private void initializeStocks() {
//         addStock(new Stock("AAPL",  "Apple Inc.",           178.50));
//         addStock(new Stock("GOOGL", "Alphabet (Google)",    142.30));
//         addStock(new Stock("MSFT",  "Microsoft Corp.",      415.70));
//         addStock(new Stock("AMZN",  "Amazon.com Inc.",      185.20));
//         addStock(new Stock("TSLA",  "Tesla Inc.",           245.60));
//         addStock(new Stock("META",  "Meta Platforms",       505.80));
//         addStock(new Stock("NVDA",  "NVIDIA Corp.",         875.40));
//         addStock(new Stock("NFLX",  "Netflix Inc.",         620.10));
//         addStock(new Stock("JPM",   "JPMorgan Chase",       200.30));
//         addStock(new Stock("V",     "Visa Inc.",            276.80));
//     }

//     /**
//      * Adds a stock to both the list and the map.
//      */
//     private void addStock(Stock stock) {
//         stockList.add(stock);
//         stockMap.put(stock.getSymbol(), stock);
//     }

//     // -------------------------------------------------------
//     // DISPLAY METHODS
//     // -------------------------------------------------------

//     /**
//      * Displays the full market as a formatted table.
//      */
//     public void displayMarket() {
//         System.out.println();
//         System.out.println("  ╔═══════════════════════════════════════════════════════╗");
//         System.out.println("  ║               📈 LIVE STOCK MARKET                   ║");
//         System.out.println("  ╚═══════════════════════════════════════════════════════╝");
//         System.out.println("  +--------+------------------------+----------+-----------+");
//         System.out.println("  | Symbol | Company                | Price    | Change    |");
//         System.out.println("  +--------+------------------------+----------+-----------+");

//         for (Stock stock : stockList) {
//             double change  = stock.getPriceChangePercent();
//             String arrow   = (change >= 0) ? "▲" : "▼";
//             String color   = (change >= 0) ? "+" : "";

//             System.out.printf("  | %-6s | %-22s | $%7.2f | %s%s%.2f%%%n",
//                     stock.getSymbol(),
//                     stock.getCompanyName(),
//                     stock.getPrice(),
//                     arrow,
//                     color,
//                     Math.abs(change));
//         }

//         System.out.println("  +--------+------------------------+----------+-----------+");
//         System.out.println("  | Prices update randomly. Last update: just now         |");
//         System.out.println("  +--------+------------------------+----------+-----------+");
//     }

//     // -------------------------------------------------------
//     // SEARCH STOCK BY SYMBOL
//     // -------------------------------------------------------

//     /**
//      * Searches for a stock by its symbol (case-insensitive).
//      * Returns null if not found.
//      */
//     public Stock getStock(String symbol) {
//         return stockMap.get(symbol.toUpperCase());
//     }

//     /**
//      * Searches and displays details for a specific stock symbol.
//      */
//     public void searchAndDisplay(String symbol) {
//         Stock stock = getStock(symbol);
//         if (stock == null) {
//             System.out.println("  [NOT FOUND] No stock with symbol: " + symbol.toUpperCase());
//         } else {
//             System.out.println();
//             System.out.println("  ┌─────────────────────────────────────────┐");
//             System.out.printf ("  │  Symbol  : %-28s │%n", stock.getSymbol());
//             System.out.printf ("  │  Company : %-28s │%n", stock.getCompanyName());
//             System.out.printf ("  │  Price   : $%-27.2f │%n", stock.getPrice());

//             double chg = stock.getPriceChangePercent();
//             String sign = (chg >= 0) ? "+" : "";
//             System.out.printf ("  │  Change  : %s%.2f%%%-24s │%n", sign, chg, "");
//             System.out.println("  └─────────────────────────────────────────┘");
//         }
//     }

//     // -------------------------------------------------------
//     // PRICE SIMULATION
//     // -------------------------------------------------------

//     /**
//      * Randomly updates all stock prices to simulate live market.
//      * Each stock changes by ±0.5% to ±3.0% randomly.
//      * This is called from the main menu to keep prices "live".
//      */
//     public void simulatePriceUpdate() {
//         for (Stock stock : stockList) {
//             // Random change between -3% and +3%
//             double changePercent = (random.nextDouble() * 6.0) - 3.0;
//             double newPrice = stock.getPrice() * (1 + changePercent / 100);

//             // Prevent prices from going below $1.00
//             newPrice = Math.max(1.0, newPrice);

//             stock.setPrice(Math.round(newPrice * 100.0) / 100.0); // round to 2 decimals
//         }
//         System.out.println("  [Market] Prices updated!");
//     }

//     // -------------------------------------------------------
//     // GETTER
//     // -------------------------------------------------------

//     public ArrayList<Stock> getStockList() {
//         return stockList;
//     }

//     /**
//      * Checks if a stock symbol exists in the market.
//      */
//     public boolean stockExists(String symbol) {
//         return stockMap.containsKey(symbol.toUpperCase());
//     }
// }


package stocktrading;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

/**
 * =========================================================
 * CLASS: Market
 * =========================================================
 * PURPOSE:
 * Simulates the Nepal Stock Exchange (NEPSE)
 * with real Nepali companies and sectors.
 * =========================================================
 */

public class Market {

    // -------------------------------------------------------
    // FIELDS
    // -------------------------------------------------------

    private ArrayList<Stock> stockList;
    private HashMap<String, Stock> stockMap;
    private Random random;

    // -------------------------------------------------------
    // CONSTRUCTOR
    // -------------------------------------------------------

    public Market() {

        stockList = new ArrayList<>();
        stockMap = new HashMap<>();
        random = new Random();

        initializeStocks();
    }

    // -------------------------------------------------------
    // INITIALIZE NEPSE STOCKS
    // -------------------------------------------------------

    private void initializeStocks() {

        // Commercial Banks

        addStock(new Stock(
                "NABIL",
                "Nabil Bank Ltd.",
                "Commercial Bank",
                650.00));

        addStock(new Stock(
                "EBL",
                "Everest Bank Ltd.",
                "Commercial Bank",
                720.00));

        addStock(new Stock(
                "NICA",
                "NIC Asia Bank",
                "Commercial Bank",
                540.00));

        addStock(new Stock(
                "SBI",
                "Nepal SBI Bank",
                "Commercial Bank",
                510.00));

        // Hydropower

        addStock(new Stock(
                "UPPER",
                "Upper Tamakoshi",
                "Hydropower",
                240.00));

        addStock(new Stock(
                "NHPC",
                "National Hydro Power",
                "Hydropower",
                195.00));

        addStock(new Stock(
                "AKPL",
                "Arun Kabeli Power",
                "Hydropower",
                225.00));

        // Insurance

        addStock(new Stock(
                "NLIC",
                "Nepal Life Insurance",
                "Life Insurance",
                870.00));

        addStock(new Stock(
                "LICN",
                "LIC Nepal",
                "Life Insurance",
                1250.00));

        addStock(new Stock(
                "NICL",
                "Nepal Insurance",
                "Non-Life Insurance",
                760.00));

        // Finance

        addStock(new Stock(
                "GFCL",
                "Goodwill Finance",
                "Finance",
                420.00));

        addStock(new Stock(
                "MPFL",
                "Multipurpose Finance",
                "Finance",
                355.00));

        // Hotels

        addStock(new Stock(
                "SHL",
                "Soaltee Hotel",
                "Hotel & Tourism",
                540.00));

        addStock(new Stock(
                "OHL",
                "Oriental Hotels",
                "Hotel & Tourism",
                690.00));

        // Manufacturing

        addStock(new Stock(
                "UNL",
                "Unilever Nepal",
                "Manufacturing",
                38000.00));

        addStock(new Stock(
                "BNT",
                "Bottlers Nepal Tarai",
                "Manufacturing",
                13500.00));

        // Investment

        addStock(new Stock(
                "CIT",
                "Citizen Investment Trust",
                "Investment",
                2450.00));

        addStock(new Stock(
                "HIDCL",
                "Hydroelectricity Investment",
                "Investment",
                210.00));
    }

    // -------------------------------------------------------
    // ADD STOCK
    // -------------------------------------------------------

    private void addStock(Stock stock) {

        stockList.add(stock);
        stockMap.put(
                stock.getSymbol().toUpperCase(),
                stock
        );
    }

    // -------------------------------------------------------
    // DISPLAY MARKET
    // -------------------------------------------------------

    public void displayMarket() {

        System.out.println();
        System.out.println("==============================================================");
        System.out.println("                 NEPAL STOCK EXCHANGE (NEPSE)");
        System.out.println("==============================================================");

        System.out.printf(
                "%-6s %-25s %-18s %-12s %-10s%n",
                "SYM",
                "COMPANY",
                "SECTOR",
                "PRICE",
                "CHANGE"
        );

        System.out.println("--------------------------------------------------------------");

        for (Stock stock : stockList) {

            double change =
                    stock.getPriceChangePercent();

            String sign =
                    (change >= 0)
                            ? "▲"
                            : "▼";

            System.out.printf(
                    "%-6s %-25s %-18s Rs.%-8.2f %s %.2f%%%n",
                    stock.getSymbol(),
                    stock.getCompanyName(),
                    stock.getSector(),
                    stock.getPrice(),
                    sign,
                    Math.abs(change)
            );
        }

        System.out.println("--------------------------------------------------------------");
    }

    // -------------------------------------------------------
    // SEARCH STOCK
    // -------------------------------------------------------

    public Stock getStock(String symbol) {

        return stockMap.get(
                symbol.toUpperCase()
        );
    }

    // -------------------------------------------------------
    // DISPLAY STOCK DETAILS
    // -------------------------------------------------------

    public void searchAndDisplay(String symbol) {

        Stock stock = getStock(symbol);

        if (stock == null) {

            System.out.println(
                    "Stock not found."
            );

            return;
        }

        System.out.println();
        System.out.println("Stock Details");
        System.out.println("---------------------------");

        System.out.println(
                "Symbol  : " + stock.getSymbol());

        System.out.println(
                "Company : " + stock.getCompanyName());

        System.out.println(
                "Sector  : " + stock.getSector());

        System.out.println(
                "Price   : Rs. " + stock.getPrice());

        System.out.printf(
                "Change  : %.2f%%%n",
                stock.getPriceChangePercent()
        );
    }

    // -------------------------------------------------------
    // DISPLAY STOCKS BY SECTOR
    // -------------------------------------------------------

    public void displayBySector(String sector) {

        System.out.println(
                "\nStocks in Sector: "
                        + sector);

        System.out.println(
                "-----------------------------------------");

        boolean found = false;

        for (Stock stock : stockList) {

            if (stock.getSector()
                    .equalsIgnoreCase(sector)) {

                System.out.println(stock);

                found = true;
            }
        }

        if (!found) {

            System.out.println(
                    "No stocks found."
            );
        }
    }

    // -------------------------------------------------------
    // PRICE SIMULATION
    // -------------------------------------------------------

    public void simulatePriceUpdate() {

        for (Stock stock : stockList) {

            // NEPSE style fluctuation
            // -2% to +2%

            double changePercent =
                    (random.nextDouble() * 4)
                            - 2;

            double newPrice =
                    stock.getPrice()
                            * (1 + changePercent / 100);

            if (newPrice < 100) {
                newPrice = 100;
            }

            stock.setPrice(
                    Math.round(newPrice * 100.0)
                            / 100.0
            );
        }

        System.out.println(
                "\n[NEPSE Market Updated]"
        );
    }

    // -------------------------------------------------------
    // UTILITIES
    // -------------------------------------------------------

    public boolean stockExists(String symbol) {

        return stockMap.containsKey(
                symbol.toUpperCase()
        );
    }

    public ArrayList<Stock> getStockList() {
        return stockList;
    }
}
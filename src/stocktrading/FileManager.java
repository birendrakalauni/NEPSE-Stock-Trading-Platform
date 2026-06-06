package stocktrading;

import java.io.*;
import java.util.ArrayList;
import java.util.HashMap;

/**
 * =========================================================
 * CLASS: FileManager
 * =========================================================
 * PURPOSE: Handles all file I/O (Input/Output) operations.
 * Saves user data, portfolio, and transaction history to disk.
 * Loads them back when the program starts.
 *
 * OOP CONCEPTS USED:
 *   - Static methods: can be called without creating an object
 *   - Exception handling: try-catch for file errors
 *   - File I/O: BufferedReader/Writer for text files
 *
 * FILE FORMAT OVERVIEW:
 *   users.txt        → stores all users (username, password, cash)
 *   portfolio_<user>.txt → each user's holdings and transactions
 * =========================================================
 */
public class FileManager {

    // -------------------------------------------------------
    // FILE PATH CONSTANTS
    // -------------------------------------------------------
    private static final String DATA_DIR       = "data/";
    private static final String USERS_FILE     = DATA_DIR + "users.txt";
    private static final String PORTFOLIO_FILE = DATA_DIR + "portfolio_";
    // Full path example: data/portfolio_john.txt

    // -------------------------------------------------------
    // INITIALIZATION — creates data folder if it doesn't exist
    // -------------------------------------------------------
    static {
        File dir = new File(DATA_DIR);
        if (!dir.exists()) {
            dir.mkdirs(); // create the data/ directory
        }
    }

    // =========================================================
    // SAVE & LOAD USERS
    // =========================================================

    /**
     * Saves all users to users.txt.
     * Format per line: username,password,cashBalance
     *
     * @param users HashMap of username → User objects
     */
    public static void saveUsers(HashMap<String, User> users) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(USERS_FILE))) {

            for (User user : users.values()) {
                // Write one user per line: name,password,cash
                writer.write(user.getUsername() + ","
                           + user.getPassword()    + ","
                           + user.getCashBalance());
                writer.newLine(); // move to next line
            }

            System.out.println("  [Saved] User accounts saved successfully.");

        } catch (IOException e) {
            System.out.println("  [ERROR] Could not save users: " + e.getMessage());
        }
    }

    /**
     * Loads all users from users.txt.
     * Returns empty HashMap if file doesn't exist yet.
     */
    public static HashMap<String, User> loadUsers() {
        HashMap<String, User> users = new HashMap<>();
        File file = new File(USERS_FILE);

        // If no save file exists yet, return empty map
        if (!file.exists()) return users;

        try (BufferedReader reader = new BufferedReader(new FileReader(USERS_FILE))) {
            String line;

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split(",");
                // parts[0]=username, [1]=password, [2]=cashBalance
                if (parts.length == 3) {
                    String username = parts[0];
                    String password = parts[1];
                    double cash     = Double.parseDouble(parts[2]);

                    User user = new User(username, password, cash);
                    users.put(username, user);
                }
            }

            System.out.println("  [Loaded] " + users.size() + " user account(s) loaded.");

        } catch (IOException e) {
            System.out.println("  [ERROR] Could not load users: " + e.getMessage());
        }

        return users;
    }

    // =========================================================
    // SAVE & LOAD PORTFOLIO (per user)
    // =========================================================

    /**
     * Saves a user's portfolio to their own file.
     *
     * FILE FORMAT:
     * HOLDINGS section:  HOLDING,SYMBOL,QUANTITY,AVGPRICE
     * TRANSACTIONS:      BUY/SELL,SYMBOL,QTY,PRICE,TIMESTAMP
     *
     * @param user The user whose portfolio to save
     */
    public static void savePortfolio(User user) {
        String filePath = PORTFOLIO_FILE + user.getUsername() + ".txt";
        Portfolio portfolio = user.getPortfolio();

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {

            // --- Write holdings ---
            writer.write("# HOLDINGS");
            writer.newLine();
            HashMap<String, Integer>  holdings = portfolio.getHoldings();
            HashMap<String, Double>   avgPrices = portfolio.getAverageBuyPrices();

            for (String symbol : holdings.keySet()) {
                writer.write("HOLDING," + symbol + ","
                           + holdings.get(symbol) + ","
                           + avgPrices.get(symbol));
                writer.newLine();
            }

            // --- Write transaction history ---
            writer.write("# TRANSACTIONS");
            writer.newLine();
            ArrayList<Transaction> txList = portfolio.getTransactionHistory();

            for (Transaction t : txList) {
                writer.write(t.toCsvLine());
                writer.newLine();
            }

            System.out.println("  [Saved] Portfolio for '" + user.getUsername() + "' saved.");

        } catch (IOException e) {
            System.out.println("  [ERROR] Could not save portfolio: " + e.getMessage());
        }
    }

    /**
     * Loads a user's portfolio from their save file.
     * Populates their Portfolio object with holdings and history.
     *
     * @param user The user to load portfolio data into
     */
    public static void loadPortfolio(User user) {
        String filePath = PORTFOLIO_FILE + user.getUsername() + ".txt";
        File file = new File(filePath);

        if (!file.exists()) return; // No saved portfolio yet — that's OK

        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            Portfolio portfolio = user.getPortfolio();

            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty() || line.startsWith("#")) continue;

                String[] parts = line.split(",");

                if (parts[0].equals("HOLDING")) {
                    // Format: HOLDING,SYMBOL,QTY,AVGPRICE
                    String symbol   = parts[1];
                    int    qty      = Integer.parseInt(parts[2]);
                    double avgPrice = Double.parseDouble(parts[3]);
                    portfolio.setHolding(symbol, qty, avgPrice);

                } else if (parts[0].equals(Transaction.BUY)
                        || parts[0].equals(Transaction.SELL)) {
                    // Format: BUY/SELL,SYMBOL,QTY,PRICE,TIMESTAMP
                    Transaction t = Transaction.fromCsvLine(line);
                    portfolio.addTransactionDirectly(t);
                }
            }

            System.out.println("  [Loaded] Portfolio for '" + user.getUsername() + "' loaded.");

        } catch (IOException e) {
            System.out.println("  [ERROR] Could not load portfolio: " + e.getMessage());
        }
    }

    // =========================================================
    // SAVE ALL DATA — convenience method
    // =========================================================

    /**
     * Saves everything: all users and all portfolios.
     * Called when user chooses "Save & Exit" from menu.
     */
    public static void saveAll(HashMap<String, User> users) {
        System.out.println("\n  Saving all data...");
        saveUsers(users);
        for (User user : users.values()) {
            savePortfolio(user);
        }
        System.out.println("  All data saved successfully!");
    }
}

import java.sql.*;
import java.util.Scanner;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public class Task1 {
    private static final String DB_URL = "jdbc:mysql://localhost:3306/railway";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "Navya@123";

    static Scanner sc = new Scanner(System.in);
    static boolean loggedIn = false;
    static String currentUser = "";

    public static void main(String[] args) {
        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            return;
        }

        while (true) {
            if (!loggedIn) {
                System.out.println("\n--- Railway Reservation System ---");
                System.out.println("1. Login");
                System.out.println("2. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> login();
                    case 2 -> {
                        System.out.println("Goodbye!");
                        return;
                    }
                    default -> System.out.println("Invalid choice! Try again.");
                }
            } else {
                System.out.println("\n--- Welcome, " + currentUser + " ---");
                System.out.println("1. Add PNR Record");
                System.out.println("2. Show All Records");
                System.out.println("3. Delete Record");
                System.out.println("4. Logout");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();
                sc.nextLine();

                switch (choice) {
                    case 1 -> addPnr();
                    case 2 -> showPnr();
                    case 3 -> deletePnr();
                    case 4 -> logout();
                    default -> System.out.println("Invalid choice! Try again.");
                }
            }
        }
    }

    // LOGIN
    private static void login() {
        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                loggedIn = true;
                currentUser = username;
                System.out.println("✅ Login successful!");
            } else {
                System.out.println("❌ Invalid username or password!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // LOGOUT
    private static void logout() {
        loggedIn = false;
        currentUser = "";
        System.out.println("✅ Logged out successfully!");
    }

    // ADD PNR
    private static void addPnr() {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            System.out.print("Enter port number: ");
            int portnumber = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter passenger number: ");
            String passengernumber = sc.nextLine();

            System.out.print("Enter train number: ");
            String trainnumber = sc.nextLine();

            System.out.print("Enter class type: ");
            String classtype = sc.nextLine();

            String journeyDate;
            SimpleDateFormat sdf = new SimpleDateFormat("MM dd yyyy");
            sdf.setLenient(false);
            while (true) {
                System.out.print("Enter journey date (MM DD YYYY): ");
                String input = sc.nextLine();
                try {
                    sdf.parse(input);
                    journeyDate = input;
                    break;
                } catch (ParseException e) {
                    System.out.println("Invalid date format! Please try again.");
                }
            }

            System.out.print("Enter from station: ");
            String from = sc.nextLine();

            System.out.print("Enter to station: ");
            String to = sc.nextLine();

            String sql = "INSERT INTO pnr_records(username, portnumber, passengernumber, trainnumber, classtype, journeydate, from_station, to_station) VALUES (?, ?, ?, ?, ?, STR_TO_DATE(?, '%m %d %Y'), ?, ?)";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, currentUser);
            stmt.setInt(2, portnumber);
            stmt.setString(3, passengernumber);
            stmt.setString(4, trainnumber);
            stmt.setString(5, classtype);
            stmt.setString(6, journeyDate);
            stmt.setString(7, from);
            stmt.setString(8, to);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ PNR record inserted successfully!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // SHOW PNR
    private static void showPnr() {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            String sql = "SELECT * FROM pnr_records WHERE username = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, currentUser);

            ResultSet rs = stmt.executeQuery();
            System.out.println("\n--- Your PNR Records ---");
            while (rs.next()) {
                System.out.println("Port: " + rs.getInt("portnumber") +
                                   ", Passenger: " + rs.getString("passengernumber") +
                                   ", Train: " + rs.getString("trainnumber") +
                                   ", Class: " + rs.getString("classtype") +
                                   ", Date: " + rs.getDate("journeydate") +
                                   ", From: " + rs.getString("from_station") +
                                   ", To: " + rs.getString("to_station"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // DELETE PNR
    private static void deletePnr() {
        try (Connection con = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS)) {
            System.out.print("Enter port number to delete: ");
            int portnumber = sc.nextInt();
            sc.nextLine();

            String sql = "DELETE FROM pnr_records WHERE username = ? AND portnumber = ?";
            PreparedStatement stmt = con.prepareStatement(sql);
            stmt.setString(1, currentUser);
            stmt.setInt(2, portnumber);

            int rows = stmt.executeUpdate();
            if (rows > 0) {
                System.out.println("✅ Record deleted successfully!");
            } else {
                System.out.println("❌ No record found!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}

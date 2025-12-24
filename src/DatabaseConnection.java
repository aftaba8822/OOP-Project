import java.sql.*;
import java.util.ArrayList;

public class DatabaseConnection {

    // Database configuration
    private static final String DB_URL = "jdbc:mysql://localhost:3306/movies";
    private static final String DB_USER = "root";
    private static final String DB_PASSWORD = "system123";

    // Singleton connection instance
    private static Connection connection = null;

    // ==================== CONNECTION MANAGEMENT ====================

    /**
     * Get database connection (Singleton Pattern)
     * Creates a new connection if one doesn't exist or is closed
     */
    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                // Load MySQL JDBC Driver
                Class.forName("com.mysql.cj.jdbc.Driver");

                // Create connection
                connection = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
                System.out.println("Database connected successfully!");
            }
        } catch (ClassNotFoundException e) {
            System.err.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("Database connection failed!");
            e.printStackTrace();
        }
        return connection;
    }

    /**
     * Close and save the database connection
     */
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                connection = null;
                System.out.println("Database connection closed.");
            }
        } catch (SQLException e) {
            System.err.println("Error closing connection!");
            e.printStackTrace();
        }
    }

    /**
     * Check if database connection is active
     */
    public static boolean isConnected() {
        try {
            return connection != null && !connection.isClosed();
        } catch (SQLException e) {
            return false;
        }
    }

    // ==================== DATABASE INITIALIZATION ====================

    /**
     * Initialize database - create tables if they don't exist
     */

    /**
     * Create movies table matching Movie class (title, genre, time, price)
     */

    /**
     * Create tickets table for bookings
     */

    // ==================== MOVIE CRUD OPERATIONS ====================

    /**
     * Insert a new movie into database
     */
    public static boolean insertMovie(Movie movie) {
        String sql = "INSERT INTO movies (title, genre, showtime, price) VALUES (?, ?, ?, ?)";

        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, movie.getTitle());
            pstmt.setString(2, movie.getGenre());
            pstmt.setString(3, movie.getTime());
            pstmt.setDouble(4, movie.getPrice());

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Movie '" + movie.getTitle() + "' added to database.");
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error inserting movie: " + movie.getTitle());
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Insert movie using individual parameters
     */
    public static boolean insertMovie(String title, String genre, String time, double price) {
        return insertMovie(new Movie(title, genre, time, price));
    }

    /**
     * Get all movies from database
     */
    public static ArrayList<Movie> getAllMovies() {
        ArrayList<Movie> movies = new ArrayList<>();
        String sql = "SELECT * FROM movies ORDER BY id";

        try (Statement stmt = getConnection().createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Movie movie = new Movie(
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("showtime"),
                        rs.getDouble("price"));
                movies.add(movie);
            }
        } catch (SQLException e) {
            System.err.println("Error fetching movies!");
            e.printStackTrace();
        }
        return movies;
    }

    /**
     * Delete a movie by title
     */
    public static boolean deleteMovie(String title) {
        String sql = "DELETE FROM movies WHERE title = ?";

        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, title);
            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Movie '" + title + "' deleted.");
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error deleting movie: " + title);
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Update movie details
     */
    public static boolean updateMovie(String oldTitle, Movie updatedMovie) {
        String sql = "UPDATE movies SET title=?, genre=?, showtime=?, price=? WHERE title=?";

        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, updatedMovie.getTitle());
            pstmt.setString(2, updatedMovie.getGenre());
            pstmt.setString(3, updatedMovie.getTime());
            pstmt.setDouble(4, updatedMovie.getPrice());
            pstmt.setString(5, oldTitle);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Movie '" + oldTitle + "' updated.");
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error updating movie: " + oldTitle);
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Find movie by title
     */
    public static Movie findMovie(String title) {
        String sql = "SELECT * FROM movies WHERE title = ?";

        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, title);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return new Movie(
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getString("showtime"),
                        rs.getDouble("price"));
            }
        } catch (SQLException e) {
            System.err.println("Error finding movie: " + title);
            e.printStackTrace();
        }
        return null;
    }

    // ==================== TICKET OPERATIONS ====================

    /**
     * Save a ticket booking to database
     */
    public static boolean saveTicket(Ticket ticket, String ticketId, String customerName,
            Movie movie, int seats, double totalPrice) {
        String sql = "INSERT INTO tickets (ticket_id, customer_name, movie_title, movie_genre, movie_time, seats, total_price) VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = getConnection().prepareStatement(sql)) {
            pstmt.setString(1, ticketId);
            pstmt.setString(2, customerName);
            pstmt.setString(3, movie.getTitle());
            pstmt.setString(4, movie.getGenre());
            pstmt.setString(5, movie.getTime());
            pstmt.setInt(6, seats);
            pstmt.setDouble(7, totalPrice);

            int rows = pstmt.executeUpdate();
            if (rows > 0) {
                System.out.println("Ticket booked successfully!");
                return true;
            }
        } catch (SQLException e) {
            System.err.println("Error saving ticket!");
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Count total movies in database
     */
    public static int getMovieCount() {
        String sql = "SELECT COUNT(*) FROM movies";
        try (Statement stmt = getConnection().createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    // ==================== SAMPLE DATA ====================

    /**
     * Add sample movies to database (same as DataManager)
     */

    // ==================== MAIN METHOD (Testing) ====================

    public static void main(String[] args) {
        System.out.println("=== Database Connection Test ===\n");

        // Connect to database
        getConnection();

        if (isConnected()) {

            // Display all movies
            System.out.println("\n--- Movies in Database ---");
            ArrayList<Movie> movies = getAllMovies();
            for (Movie m : movies) {
                System.out.println(
                        "  - " + m.getTitle() + " | " + m.getGenre() + " | " + m.getTime() + " | PKR " + m.getPrice());
            }

            // Close connection
            closeConnection();
        }

        System.out.println("\n=== Test Complete ===");
    }
}

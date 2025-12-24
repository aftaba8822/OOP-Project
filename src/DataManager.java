import java.util.ArrayList;

public class DataManager {
    public static ArrayList<Movie> movies = new ArrayList<>();
    public static ArrayList<Ticket> bookings = new ArrayList<>();

    // Static initializer - loads movies from database
    static {
        initializeFromDatabase();
    }

    /**
     * Initialize data from database
     */
    public static void initializeFromDatabase() {
        // Connect to database
        DatabaseConnection.getConnection();

        // Load movies from database
        refreshMoviesFromDatabase();
    }

    /**
     * Refresh movies list from database
     */
    public static void refreshMoviesFromDatabase() {
        movies.clear();
        movies.addAll(DatabaseConnection.getAllMovies());
        System.out.println("Loaded " + movies.size() + " movies from database.");
    }

    /**
     * Add a new movie (saves to database)
     */
    public static boolean addMovie(Movie movie) {
        if (DatabaseConnection.insertMovie(movie)) {
            refreshMoviesFromDatabase();
            return true;
        }
        return false;
    }

    /**
     * Delete a movie (deletes from database)
     */
    public static boolean deleteMovie(String title) {
        if (DatabaseConnection.deleteMovie(title)) {
            refreshMoviesFromDatabase();
            return true;
        }
        return false;
    }

    /**
     * Delete movie by index (deletes from database)
     */
    public static boolean deleteMovie(int index) {
        if (index >= 0 && index < movies.size()) {
            String title = movies.get(index).getTitle();
            return deleteMovie(title);
        }
        return false;
    }

    /**
     * Update a movie (updates in database)
     */
    public static boolean updateMovie(String oldTitle, Movie updatedMovie) {
        if (DatabaseConnection.updateMovie(oldTitle, updatedMovie)) {
            refreshMoviesFromDatabase();
            return true;
        }
        return false;
    }

    /**
     * Add a ticket (saves to database)
     */
    public static void addTicket(Ticket t) {
        bookings.add(t);
        // Save ticket to database
        DatabaseConnection.saveTicket(t, t.getTicketId(), t.getCustomerName(),
                t.getMovie(), t.getSeats(), t.getTotalPrice());
    }

    /**
     * Close database connection (call when app closes)
     */
    public static void closeDatabase() {
        DatabaseConnection.closeConnection();
    }
}

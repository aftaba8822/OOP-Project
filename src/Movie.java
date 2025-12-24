public class Movie {
    private String title;
    private String genre;
    private String time;
    private double price;

    public Movie(String title, String genre, String time, double price) {
        this.title = title;
        this.genre = genre;
        this.time = time;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public String getTime() {
        return time;
    }

    public double getPrice() {
        return price;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setGenre(String genre) {
        this.genre = genre;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return title + " (PKR " + price + ")";
    }
}

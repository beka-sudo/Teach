package library;

public class Book {
    private String title;
    private String author;
    private int pages;
    private double price;
    private boolean available;

    private static int totalBooks = 0;

    public Book() {
        this.title = "Unknown";
        this.author = "Unknown";
        this.pages = 1;
        this.price = 0;
        this.available = true;
        totalBooks++;
    }

    public Book(String title, String author, int pages, double price, boolean available) {
        this.title = title;
        this.author = author;
        setPages(pages);
        setPrice(price);
        this.available = available;
        totalBooks++;
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public int getPages() { return pages; }
    public void setPages(int pages) {
        if (pages > 0) {
            this.pages = pages;
        } else {
            this.pages = 1;
        }
    }

    public double getPrice() { return price; }
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            this.price = 0;
        }
    }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    // returns a value based on attributes
    public double getPriceWithDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            return price;
        }
        return price - price * percent / 100;
    }

    // changes the state: true if the book was given out
    public boolean borrow() {
        if (available) {
            available = false;
            return true;
        }
        return false;
    }

    // changes the state
    public void giveBack() {
        available = true;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }

    public String getInfo() {
        String status = available ? "available" : "borrowed";
        return title + " by " + author + ", " + pages + " pages, $" + price + " (" + status + ")";
    }
}
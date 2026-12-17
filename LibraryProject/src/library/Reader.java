package library;

public class Reader {
    private String name;
    private int age;
    private int borrowedBooks;
    private boolean active;

    public Reader() {
        this.name = "Unknown";
        this.age = 0;
        this.borrowedBooks = 0;
        this.active = true;
    }

    public Reader(String name, int age, int borrowedBooks, boolean active) {
        this.name = name;
        setAge(age);
        setBorrowedBooks(borrowedBooks);
        this.active = active;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }
    public void setAge(int age) {
        if (age >= 0 && age <= 120) {
            this.age = age;
        } else {
            this.age = 0;
        }
    }

    public int getBorrowedBooks() { return borrowedBooks; }
    public void setBorrowedBooks(int borrowedBooks) {
        if (borrowedBooks >= 0) {
            this.borrowedBooks = borrowedBooks;
        } else {
            this.borrowedBooks = 0;
        }
    }

    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }

    // returns a value: a reader may have at most 3 books
    public boolean canBorrow() {
        return active && borrowedBooks < 3;
    }

    // changes the state
    public boolean takeBook() {
        if (canBorrow()) {
            borrowedBooks++;
            return true;
        }
        return false;
    }

    // changes the state
    public void returnBook() {
        if (borrowedBooks > 0) {
            borrowedBooks--;
        }
    }

    public String getInfo() {
        return name + ", age " + age + ", books: " + borrowedBooks + ", active: " + active;
    }
}
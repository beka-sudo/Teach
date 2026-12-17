package library;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // --- Constructors: no-argument and parameterized ---
        Book emptyBook = new Book();
        Book book1 = new Book("Dune", "Frank Herbert", 412, 15.5, true);
        Book book2 = new Book("1984", "George Orwell", 328, 12.0, true);
        Book book3 = new Book("Hamlet", "William Shakespeare", 160, 8.0, false);

        Librarian librarian = new Librarian("Anna", 5, 1200, false);

        // --- Scanner: a reader created from user input ---
        System.out.print("Enter reader name: ");
        String name = scanner.nextLine();
        System.out.print("Enter reader age: ");
        int age = scanner.nextInt();
        Reader reader = new Reader(name, age, 0, true);
        Reader guest = new Reader();

        System.out.println("\n=== Initial state ===");
        System.out.println(emptyBook.getInfo());
        System.out.println(book1.getInfo());
        System.out.println(reader.getInfo());
        System.out.println(guest.getInfo());
        System.out.println(librarian.getInfo());

        // --- Getters and setters: before and after ---
        System.out.println("\n=== Setters ===");
        System.out.println("Before: " + emptyBook.getInfo());
        emptyBook.setTitle("Brave New World");
        emptyBook.setAuthor("Aldous Huxley");
        emptyBook.setPages(311);
        emptyBook.setPrice(-5); // invalid, validation sets 0
        System.out.println("After:  " + emptyBook.getInfo());

        // --- Non-static methods ---
        System.out.println("\n=== Methods ===");
        System.out.println("Price of Dune with 20% discount: " + book1.getPriceWithDiscount(20));
        librarian.startShift();
        librarian.raiseSalary(10);
        System.out.println(librarian.getInfo());
        System.out.println("Yearly salary: " + librarian.getYearlySalary());

        if (reader.canBorrow() && book1.borrow()) {
            reader.takeBook();
            System.out.println(reader.getName() + " took " + book1.getTitle());
        }
        System.out.println("Borrow Hamlet: " + book3.borrow()); // false, already borrowed
        System.out.println(reader.getInfo());
        reader.returnBook();
        book1.giveBack();
        System.out.println("After return: " + reader.getInfo() + " | " + book1.getInfo());

        // --- Array of objects processed in a loop ---
        Book[] books = {book1, book2, book3};
        System.out.println("\n=== All books ===");
        for (int i = 0; i < books.length; i++) {
            System.out.println((i + 1) + ". " + books[i].getInfo()
                    + " | with 10% discount: " + books[i].getPriceWithDiscount(10));
        }

        // --- Static method through the class name ---
        System.out.println("\nTotal books created: " + Book.getTotalBooks());

        scanner.close();
    }
}
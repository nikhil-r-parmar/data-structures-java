
// A library tracks how many book objects have been registered.

class Book {
    static int totalBook = 0;
    int bookId;

    void registerBook() {
        totalBook++;
    }
}

public class SharedCounter {
    public static void main(String[] args) {
        Book b1 = new Book();
        Book b2 = new Book();
        Book b3 = new Book();

        b1.bookId = 101;
        b2.bookId = 102;
        b3.bookId = 103;

        System.out.println("Book ID: " + b1.bookId);
        System.out.println("Book ID: " + b2.bookId);
        System.out.println("Book ID: " + b3.bookId);

        b1.registerBook();
        b2.registerBook();
        b3.registerBook();

        System.out.println("\nTotal Registered Books: " + Book.totalBook);

    }
}

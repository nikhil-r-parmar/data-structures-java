
// The following program works, but its names are poorly chosen. Refactor it using Java naming conventions without changing its behaviour.

class Book {
    private int bookId;
    private int bookPages;
    static int totalBooks = 0;

    Book(int bookId, int bookPages) {
        this.bookId = bookId;
        this.bookPages = bookPages;
        totalBooks++;
    }

    public int getBookId() {
        return bookId;
    }

    public int getBookPages() {
        return bookPages;
    }

    public static int getTotalBooks() {
        return totalBooks;
    }
}

public class NamingReview {
    public static void main(String[] args) {
        Book book = new Book(501, 240);

        System.out.println("Book ID: " + book.getBookId());
        System.out.println("Pages: " + book.getBookPages());
        System.out.println("Total Books: " + Book.getTotalBooks());
    }
}
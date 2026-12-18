
// Create a small book record program.

// Choose your own valid and conventional names for the classes, fields, constructor, getter methods and object variable.

class Book {
    private int bookId;
    private int pageCount;

    Book(int bookId, int pageCount) {
        this.bookId = bookId;
        this.pageCount = pageCount;
    }

    public int getBookId() {
        return bookId;
    }

    public int getPageCount() {
        return pageCount;
    }

}

public class NamingConventions {
    public static void main(String[] args) {

        Book b = new Book(501, 240);

        System.out.println("Book id: " + b.getBookId());
        System.out.println("Page Count: " + b.getPageCount());
        
    }    
}

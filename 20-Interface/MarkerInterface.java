

// A marker interface contains no methods or constants.
// Its purpose is to mark a class as belonging to a particular category.

interface Printable {

}

class Document implements Printable {

}

public class MarkerInterface {
    public static void main(String[] args) {
        Document doc = new Document();
        System.out.println("Document is marked as Printable");
    }
}

import java.util.ArrayList;
import java.util.List;

/**
 * Tracks the library's books: the main inventory (available) and the lending inventory (borrowed).
 */
public class Inventory {

    private final List<Book> mainInventory = new ArrayList<>();
    private final List<Book> lendingInventory = new ArrayList<>();

    /** Creates a Book and adds it to the main inventory. Returns false if the id is already used. */
    public boolean addBook(int id, String title, String author, String isbn, int pages) {
        if (findById(mainInventory, id) != null || findById(lendingInventory, id) != null) {
            return false;
        }
        mainInventory.add(new Book(id, title, author, isbn, pages));
        return true;
    }

    /** Moves a book from the main inventory to the lending inventory. */
    public boolean borrowBook(int id) {
        return moveBook(id, mainInventory, lendingInventory);
    }

    /** Moves a book from the lending inventory back to the main inventory. */
    public boolean returnBook(int id) {
        return moveBook(id, lendingInventory, mainInventory);
    }

    /** Prints every book currently available in the main inventory. */
    public void printAll() {
        mainInventory.forEach(Book::printBookInfo);
    }

    /** Returns every available book whose title contains the search text, ignoring case. */
    public List<Book> searchByTitle(String title) {
        String query = title.toLowerCase();
        List<Book> matches = new ArrayList<>();
        for (Book book : mainInventory) {
            if (book.getTitle().toLowerCase().contains(query)) {
                matches.add(book);
            }
        }
        return matches;
    }

    public int getMainInventoryCount() { return mainInventory.size(); }
    public int getBorrowedCount() { return lendingInventory.size(); }

    /** True if the id is currently in the lending inventory (used to explain a failed borrow). */
    public boolean isBorrowed(int id) {
        return findById(lendingInventory, id) != null;
    }

    /** Shared by borrow and return: find the book in one list and move it to the other. */
    private boolean moveBook(int id, List<Book> from, List<Book> to) {
        Book book = findById(from, id);
        if (book == null) {
            return false;
        }
        from.remove(book);
        to.add(book);
        return true;
    }

    private Book findById(List<Book> books, int id) {
        for (Book book : books) {
            if (book.getId() == id) {
                return book;
            }
        }
        return null;
    }
}

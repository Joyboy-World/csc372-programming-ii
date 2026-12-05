/**
 * A single book in the library. Holds the five required fields and prints itself.
 */
public class Book {

    private int id;
    private String title;
    private String author;
    private String isbn;
    private int pages;

    public Book() {
        this(0, "", "", "", 0);
    }

    public Book(int id, String title, String author, String isbn, int pages) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.pages = pages;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getPages() { return pages; }
    public void setPages(int pages) { this.pages = pages; }

    /** Prints this book's details on one line. */
    public void printBookInfo() {
        System.out.printf("ID: %-5d | Title: %-28s | Author: %-20s | ISBN: %-14s | Pages: %d%n",
                id, title, author, isbn, pages);
    }
}

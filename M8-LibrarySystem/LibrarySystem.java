import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Menu-driven Basic Library System: add, borrow, return, search, and print books.
 */
public class LibrarySystem {

    private static final Scanner input = new Scanner(System.in);
    private static final Inventory inventory = new Inventory();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");
            switch (choice) {
                case 1 -> addBook();
                case 2 -> borrowBook();
                case 3 -> returnBook();
                case 4 -> searchByTitle();
                case 5 -> printAllBooks();
                case 6 -> running = false;
                default -> System.out.println("Invalid option. Please choose 1-6.");
            }
        }
        System.out.println("Exiting the program. Goodbye!");
        input.close();
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== Library Menu =====");
        System.out.println("1. Add Book       3. Return Book       5. Print All Books");
        System.out.println("2. Borrow Book    4. Search by Title   6. Exit");
    }

    private static void addBook() {
        int id = readInt("Enter book ID: ");
        String title = readLine("Enter title: ");
        String author = readLine("Enter author: ");
        String isbn = readLine("Enter ISBN: ");
        int pages = readInt("Enter number of pages: ");
        if (inventory.addBook(id, title, author, isbn, pages)) {
            System.out.println("Book added to the library.");
        } else {
            System.out.println("A book with ID " + id + " already exists. Book not added.");
        }
        printQuantity();
    }

    private static void borrowBook() {
        int id = readInt("Enter the ID of the book to borrow: ");
        if (inventory.borrowBook(id)) {
            System.out.println("Book successfully borrowed.");
        } else if (inventory.isBorrowed(id)) {
            System.out.println("Book ID " + id + " is already borrowed.");
        } else {
            System.out.println("No book with ID " + id + " was found.");
        }
        printQuantity();
    }

    private static void returnBook() {
        if (inventory.getBorrowedCount() == 0) {
            System.out.println("No books are currently borrowed, so there is nothing to return.");
            return;
        }
        int id = readInt("Enter the ID of the book to return: ");
        if (inventory.returnBook(id)) {
            System.out.println("Book successfully returned.");
        } else {
            System.out.println("Book ID " + id + " is not in the lending list. Return failed.");
        }
        printQuantity();
    }

    private static void searchByTitle() {
        String query = readLine("Enter full or partial title: ");
        List<Book> matches = inventory.searchByTitle(query);
        if (matches.isEmpty()) {
            System.out.println("No matching book found.");
        } else {
            System.out.println(matches.size() + " matching book(s):");
            matches.forEach(Book::printBookInfo);
        }
    }

    private static void printAllBooks() {
        if (inventory.getMainInventoryCount() == 0) {
            System.out.println("No books are currently available.");
        } else {
            System.out.println("Available books:");
            inventory.printAll();
        }
        printQuantity();
    }

    private static void printQuantity() {
        System.out.println("Available: " + inventory.getMainInventoryCount()
                + " | Borrowed: " + inventory.getBorrowedCount());
    }

    /** Reads a whole number, re-prompting on non-numeric input (try/catch on InputMismatchException). */
    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                int value = input.nextInt();
                input.nextLine();          // consume the rest of the line before the next nextLine()
                return value;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input: \"" + input.nextLine().trim() + "\" is not a whole number. Try again.");
            }
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return input.nextLine().trim();
    }
}

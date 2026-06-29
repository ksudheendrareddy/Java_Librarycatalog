import java.util.*;

/**
 * Represents a single book in the library catalog.
 */
class Book {
    private String id;
    private String title;
    private String author;
    private String genre;
    private int totalCopies;
    private int availableCopies;

    public Book(String id, String title, String author, String genre, int totalCopies) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.genre = genre;
        this.totalCopies = totalCopies;
        this.availableCopies = totalCopies;
    }

    public String getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getGenre() { return genre; }
    public int getTotalCopies() { return totalCopies; }
    public int getAvailableCopies() { return availableCopies; }

    public void setAvailableCopies(int availableCopies) { this.availableCopies = availableCopies; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setGenre(String genre) { this.genre = genre; }
    public void setTotalCopies(int totalCopies) { this.totalCopies = totalCopies; }

    @Override
    public String toString() {
        return String.format("ID: %-6s | Title: %-25s | Author: %-20s | Genre: %-12s | Available: %d/%d",
                id, title, author, genre, availableCopies, totalCopies);
    }
}

/**
 * Manages the collection of books and all catalog operations.
 */
class Library {
    private Map<String, Book> catalog = new LinkedHashMap<>();
    private int nextId = 1;

    public Book addBook(String title, String author, String genre, int copies) {
        String id = "B" + String.format("%03d", nextId++);
        Book book = new Book(id, title, author, genre, copies);
        catalog.put(id, book);
        return book;
    }

    public boolean removeBook(String id) {
        return catalog.remove(id) != null;
    }

    public Book getBook(String id) {
        return catalog.get(id);
    }

    public List<Book> searchByTitle(String keyword) {
        List<Book> results = new ArrayList<>();
        for (Book b : catalog.values()) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(b);
            }
        }
        return results;
    }

    public List<Book> searchByAuthor(String keyword) {
        List<Book> results = new ArrayList<>();
        for (Book b : catalog.values()) {
            if (b.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(b);
            }
        }
        return results;
    }

    public List<Book> searchByGenre(String keyword) {
        List<Book> results = new ArrayList<>();
        for (Book b : catalog.values()) {
            if (b.getGenre().toLowerCase().contains(keyword.toLowerCase())) {
                results.add(b);
            }
        }
        return results;
    }

    public boolean issueBook(String id) {
        Book b = catalog.get(id);
        if (b != null && b.getAvailableCopies() > 0) {
            b.setAvailableCopies(b.getAvailableCopies() - 1);
            return true;
        }
        return false;
    }

    public boolean returnBook(String id) {
        Book b = catalog.get(id);
        if (b != null && b.getAvailableCopies() < b.getTotalCopies()) {
            b.setAvailableCopies(b.getAvailableCopies() + 1);
            return true;
        }
        return false;
    }

    public Collection<Book> getAllBooks() {
        return catalog.values();
    }

    public int totalBooks() {
        return catalog.size();
    }
}

/**
 * Console-based driver class with a menu-driven interface.
 */
public class LibraryCatalog {
    private static Scanner scanner = new Scanner(System.in);
    private static Library library = new Library();

    public static void main(String[] args) {
        seedSampleData();
        boolean running = true;

        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1": addBook(); break;
                case "2": removeBook(); break;
                case "3": listAllBooks(); break;
                case "4": searchMenu(); break;
                case "5": issueBook(); break;
                case "6": returnBook(); break;
                case "7":
                    running = false;
                    System.out.println("Exiting Library Catalog Tool. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n===== LIBRARY CATALOG TOOL =====");
        System.out.println("1. Add Book");
        System.out.println("2. Remove Book");
        System.out.println("3. List All Books");
        System.out.println("4. Search Books");
        System.out.println("5. Issue Book");
        System.out.println("6. Return Book");
        System.out.println("7. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addBook() {
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Author: ");
        String author = scanner.nextLine().trim();
        System.out.print("Genre: ");
        String genre = scanner.nextLine().trim();
        System.out.print("Number of copies: ");
        int copies = readInt();

        Book book = library.addBook(title, author, genre, copies);
        System.out.println("Book added successfully! Assigned ID: " + book.getId());
    }

    private static void removeBook() {
        System.out.print("Enter Book ID to remove: ");
        String id = scanner.nextLine().trim();
        if (library.removeBook(id)) {
            System.out.println("Book removed successfully.");
        } else {
            System.out.println("No book found with ID: " + id);
        }
    }

    private static void listAllBooks() {
        Collection<Book> books = library.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("Catalog is empty.");
            return;
        }
        System.out.println("\n--- Catalog (" + library.totalBooks() + " titles) ---");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    private static void searchMenu() {
        System.out.println("Search by: 1) Title  2) Author  3) Genre");
        System.out.print("Choice: ");
        String choice = scanner.nextLine().trim();
        System.out.print("Enter keyword: ");
        String keyword = scanner.nextLine().trim();

        List<Book> results;
        switch (choice) {
            case "1": results = library.searchByTitle(keyword); break;
            case "2": results = library.searchByAuthor(keyword); break;
            case "3": results = library.searchByGenre(keyword); break;
            default:
                System.out.println("Invalid search option.");
                return;
        }

        if (results.isEmpty()) {
            System.out.println("No matching books found.");
        } else {
            System.out.println("\n--- Search Results ---");
            for (Book b : results) {
                System.out.println(b);
            }
        }
    }

    private static void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        String id = scanner.nextLine().trim();
        if (library.issueBook(id)) {
            System.out.println("Book issued successfully.");
        } else {
            System.out.println("Book unavailable or invalid ID.");
        }
    }

    private static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        String id = scanner.nextLine().trim();
        if (library.returnBook(id)) {
            System.out.println("Book returned successfully.");
        } else {
            System.out.println("Invalid ID or all copies already returned.");
        }
    }

    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }

    private static void seedSampleData() {
        library.addBook("The Hobbit", "J.R.R. Tolkien", "Fantasy", 3);
        library.addBook("Clean Code", "Robert C. Martin", "Programming", 2);
        library.addBook("A Brief History of Time", "Stephen Hawking", "Science", 4);
    }
}

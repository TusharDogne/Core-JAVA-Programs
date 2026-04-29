import java.util.*;
class Book {
    private int id;
    private String title;
    private boolean issued;

    Book(int id, String title) {
        this.id = id;
        this.title = title;
        this.issued = false;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public boolean isIssued() { return issued; }
    public void setIssued(boolean issued) { this.issued = issued; }

    void display() {
        System.out.printf("%-5d | %-20s | %-10s%n", id, title, (issued ? "Issued" : "Available"));
    }
}

public class LibrarySystem {
    private static final ArrayList<Book> books = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Welcome to Library Management System ===");
        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Exit");
            System.out.print("👉 Your choice: ");

            int ch = sc.nextInt();
            switch (ch) {
                case 1 -> addBook();
                case 2 -> viewBooks();
                case 3 -> issueBook();
                case 4 -> returnBook();
                case 5 -> {
                    System.out.println("Exiting... Thank you!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }

    private static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();
        books.add(new Book(id, title));
        System.out.println("✅ Book added successfully!");
    }

    private static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }
        System.out.println("\n--- Library Books ---");
        for (Book b : books) b.display();
    }

    private static void issueBook() {
        System.out.print("Enter Book ID to issue: ");
        int id = sc.nextInt();
        for (Book b : books) {
            if (b.getId() == id && !b.isIssued()) {
                b.setIssued(true);
                System.out.println("📕 Book issued successfully!");
                return;
            }
        }
        System.out.println("❌ Book not available or already issued.");
    }

    private static void returnBook() {
        System.out.print("Enter Book ID to return: ");
        int id = sc.nextInt();
        for (Book b : books) {
            if (b.getId() == id && b.isIssued()) {
                b.setIssued(false);
                System.out.println("📗 Book returned successfully!");
                return;
            }
        }
        System.out.println("❌ Invalid book ID or book not issued.");
    }
}

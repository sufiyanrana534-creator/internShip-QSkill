
import java.util.*;

class Book {
    int id;
    String title;
    String author;
    boolean available;

    Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.available = true;
    }

    void display() {
        System.out.println("Book ID: " + id);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Status: " +
                (available ? "Available" : "Issued"));
        System.out.println("---------------------------");
    }
}

class Member {
    int id;
    String name;
    ArrayList<Integer> borrowedBooks;

    Member(int id, String name) {
        this.id = id;
        this.name = name;
        borrowedBooks = new ArrayList<>();
    }

    void display() {
        System.out.println("Member ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Borrowed Books: " + borrowedBooks);
        System.out.println("---------------------------");
    }
}

class Library {

    HashMap<Integer, Book> books = new HashMap<>();
    HashMap<Integer, Member> members = new HashMap<>();

    // Add a new book
    void addBook(int id, String title, String author) {
        if (books.containsKey(id)) {
            throw new IllegalArgumentException(
                    "Book ID already exists!");
        }

        books.put(id, new Book(id, title, author));
        System.out.println("Book added successfully!");
    }

    // Display all books
    void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books.values()) {
            b.display();
        }
    }

    // Search book
    void searchBook(int id) {
        Book b = books.get(id);

        if (b == null) {
            System.out.println("Book not found!");
        } else {
            b.display();
        }
    }

    // Search by title
    void searchByTitle(String title) {
        boolean found = false;

        for (Book b : books.values()) {
            if (b.title.toLowerCase().contains(
                    title.toLowerCase())) {
                b.display();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No matching book found.");
        }
    }

    // Update book details
    void updateBook(int id, String title, String author) {
        Book b = books.get(id);

        if (b == null) {
            System.out.println("Book not found!");
            return;
        }

        b.title = title;
        b.author = author;

        System.out.println("Book updated successfully!");
    }

    // Remove book
    void removeBook(int id) {
        Book b = books.get(id);

        if (b == null) {
            System.out.println("Book not found!");
            return;
        }

        if (!b.available) {
            System.out.println(
                    "Cannot remove an issued book!");
            return;
        }

        books.remove(id);
        System.out.println("Book removed successfully!");
    }

    // Register member
    void addMember(int id, String name) {
        if (members.containsKey(id)) {
            throw new IllegalArgumentException(
                    "Member ID already exists!");
        }

        members.put(id, new Member(id, name));
        System.out.println("Member registered successfully!");
    }

    // Display members
    void displayMembers() {
        if (members.isEmpty()) {
            System.out.println("No members registered.");
            return;
        }

        for (Member m : members.values()) {
            m.display();
        }
    }

    // Issue book
    void issueBook(int bookId, int memberId) {
        Book b = books.get(bookId);
        Member m = members.get(memberId);

        if (b == null) {
            System.out.println("Book not found!");
            return;
        }

        if (m == null) {
            System.out.println("Member not found!");
            return;
        }

        if (!b.available) {
            System.out.println("Book is already issued!");
            return;
        }

        b.available = false;
        m.borrowedBooks.add(bookId);

        System.out.println("Book issued successfully!");
    }

    // Return book
    void returnBook(int bookId, int memberId) {
        Book b = books.get(bookId);
        Member m = members.get(memberId);

        if (b == null || m == null) {
            System.out.println(
                    "Invalid book ID or member ID!");
            return;
        }

        if (!m.borrowedBooks.contains(bookId)) {
            System.out.println(
                    "This member has not borrowed this book!");
            return;
        }

        m.borrowedBooks.remove(Integer.valueOf(bookId));
        b.available = true;

        System.out.println("Book returned successfully!");
    }

    // Remove member
    void removeMember(int id) {
        Member m = members.get(id);

        if (m == null) {
            System.out.println("Member not found!");
            return;
        }

        if (!m.borrowedBooks.isEmpty()) {
            System.out.println(
                    "Member must return all books first!");
            return;
        }

        members.remove(id);
        System.out.println("Member removed successfully!");
    }
}

public class LibraryManagementSystem {

    static Scanner sc = new Scanner(System.in);

    // Read valid integer input
    static int getInt(String message) {
        while (true) {
            try {
                System.out.print(message);
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(
                        "Invalid input! Enter a valid number.");
            }
        }
    }

    // Read non-empty text
    static String getText(String message) {
        while (true) {
            System.out.print(message);
            String input = sc.nextLine().trim();

            if (!input.isEmpty()) {
                return input;
            }

            System.out.println("Input cannot be empty!");
        }
    }

    public static void main(String[] args) {

        Library library = new Library();
        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("   LIBRARY MANAGEMENT SYSTEM");
            System.out.println("================================");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by ID");
            System.out.println("4. Search Book by Title");
            System.out.println("5. Update Book");
            System.out.println("6. Remove Book");
            System.out.println("7. Register Member");
            System.out.println("8. Display Members");
            System.out.println("9. Issue Book");
            System.out.println("10. Return Book");
            System.out.println("11. Remove Member");
            System.out.println("0. Exit");
            System.out.println("================================");

            choice = getInt("Enter your choice: ");

            try {
                switch (choice) {

                    case 1:
                        int id = getInt("Enter Book ID: ");
                        String title = getText("Enter Title: ");
                        String author = getText("Enter Author: ");

                        library.addBook(id, title, author);
                        break;

                    case 2:
                        library.displayBooks();
                        break;

                    case 3:
                        id = getInt("Enter Book ID: ");
                        library.searchBook(id);
                        break;

                    case 4:
                        title = getText("Enter Book Title: ");
                        library.searchByTitle(title);
                        break;

                    case 5:
                        id = getInt("Enter Book ID: ");
                        title = getText("Enter New Title: ");
                        author = getText("Enter New Author: ");

                        library.updateBook(id, title, author);
                        break;

                    case 6:
                        id = getInt("Enter Book ID: ");
                        library.removeBook(id);
                        break;

                    case 7:
                        int memberId = getInt("Enter Member ID: ");
                        String name = getText("Enter Member Name: ");

                        library.addMember(memberId, name);
                        break;

                    case 8:
                        library.displayMembers();
                        break;

                    case 9:
                        id = getInt("Enter Book ID: ");
                        memberId = getInt("Enter Member ID: ");

                        library.issueBook(id, memberId);
                        break;

                    case 10:
                        id = getInt("Enter Book ID: ");
                        memberId = getInt("Enter Member ID: ");

                        library.returnBook(id, memberId);
                        break;

                    case 11:
                        id = getInt("Enter Member ID: ");
                        library.removeMember(id);
                        break;

                    case 0:
                        System.out.println(
                                "Thank you for using the Library System!");
                        break;

                    default:
                        System.out.println(
                                "Invalid choice! Please try again.");
                }

            } catch (IllegalArgumentException e) {
                System.out.println("Error: " + e.getMessage());
            } catch (Exception e) {
                System.out.println(
                        "An unexpected error occurred: " + e.getMessage());
            }

        } while (choice != 0);

        sc.close();
    }
}

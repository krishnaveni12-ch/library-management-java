import java.util.ArrayList;
import java.util.Scanner;

// Custom class
class Book {
    String title;

    Book(String title) {
        this.title = title;
    }
}

public class LibraryManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Book> books = new ArrayList<>();

        while (true) {

            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Remove Book");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // clear buffer

            switch (choice) {

                case 1:
                    System.out.print("Enter book title: ");
                    String title = sc.nextLine();
                    books.add(new Book(title));
                    System.out.println("Book added successfully!");
                    break;

                case 2:
                    System.out.println("\n--- All Books in Library ---");
                    if (books.isEmpty()) {
                        System.out.println("No books available.");
                    } else {
                        for (Book b : books) {
                            System.out.println("- " + b.title);
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter book title to search: ");
                    String search = sc.nextLine();

                    boolean found = false;
                    for (Book b : books) {
                        if (b.title.equalsIgnoreCase(search)) {
                            found = true;
                            break;
                        }
                    }

                    if (found) {
                        System.out.println("Book found!");
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 4:
                    System.out.print("Enter book title to remove: ");
                    String remove = sc.nextLine();

                    boolean removed = books.removeIf(b -> b.title.equalsIgnoreCase(remove));

                    if (removed) {
                        System.out.println("Book removed successfully!");
                    } else {
                        System.out.println("Book not found!");
                    }
                    break;

                case 5:
                    System.out.println("Exiting system...");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
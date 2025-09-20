import java.util.ArrayList;
import java.util.Scanner;

class Book {
    String title, author;

    Book(String title, String author) {
        this.title = title;
        this.author = author;
    }
}

public class Library_System {
    public static void main(String[] args) {
        ArrayList<Book> books = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. Add New Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by Title");
            System.out.println("4. Remove Book by Title");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();
                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();
                    books.add(new Book(title, author));
                    System.out.println("Book added successfully!");
                }
                case 2 -> {
                    if (books.isEmpty())
                        System.out.println("No books in library.");
                    else {
                        System.out.println("--- Books in Library ---");
                        for (Book b : books)
                            System.out.println("Title: " + b.title + ", Author: " + b.author);
                    }
                }
                case 3 -> {
                    System.out.print("Enter Book Title to search: ");
                    String search = sc.nextLine();
                    boolean found = false;
                    for (Book b : books) {
                        if (b.title.equalsIgnoreCase(search)) {
                            System.out.println("Found! Title: " + b.title + ", Author: " + b.author);
                            found = true;
                        }
                    }
                    if (!found)
                        System.out.println("Book not found!");
                }
                case 4 -> {
                    System.out.print("Enter Book Title to remove: ");
                    String remove = sc.nextLine();
                    boolean removed = books.removeIf(b -> b.title.equalsIgnoreCase(remove));
                    if (removed)
                        System.out.println("Book removed successfully!");
                    else
                        System.out.println("Book not found!");
                }
                case 5 -> System.out.println("Exiting Library System.");
                default -> System.out.println("Invalid choice!");
            }
        } while (choice != 5);

        sc.close();
    }
}

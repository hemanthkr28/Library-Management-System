
import java.util.Scanner;

public class LibraryManagementSystem {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        library.addBook("The Alchemist", "Paulo Coelho");
        library.addBook("1984", "George Orwell");
        library.addBook("Clean Code", "Robert C. Martin");

        library.addUser("Alice");
        library.addUser("Bob");

        while (true) {
            System.out.println("\n******** Library Management Menu ********");
            System.out.println("1. View Available Books");
            System.out.println("2. View Issued Books");
            System.out.println("3. Issue Book");
            System.out.println("4. Return Book");
            System.out.println("5. Add Book");
            System.out.println("6. Add User");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    library.viewAvailableBooks();
                    break;
                case 2:
                    library.viewIssuedBooks();
                    break;
                case 3:
                    System.out.print("Enter user name: ");
                    String user = sc.nextLine();
                    System.out.print("Enter book title to issue: ");
                    String title = sc.nextLine();
                    if (library.issueBook(user, title)) {
                        System.out.println("Book issued successfully.");
                    } else {
                        System.out.println("Book not available or user not found.");
                    }
                    break;
                case 4:
                    System.out.print("Enter user name: ");
                    String returnUser = sc.nextLine();
                    System.out.print("Enter book title to return: ");
                    String returnTitle = sc.nextLine();
                    if (library.returnBook(returnUser, returnTitle)) {
                        System.out.println("Book returned successfully.");
                    } else {
                        System.out.println("Return failed. Check user/book details.");
                    }
                    break;
                case 5:
                    System.out.print("Enter book title: ");
                    String newTitle = sc.nextLine();
                    System.out.print("Enter author name: ");
                    String author = sc.nextLine();
                    library.addBook(newTitle, author);
                    System.out.println("Book added successfully.");
                    break;
                case 6:
                    System.out.print("Enter new user name: ");
                    String newUser = sc.nextLine();
                    library.addUser(newUser);
                    System.out.println("User added successfully.");
                    break;
                case 7:
                    System.out.println("Exiting Library System...");
                    sc.close();
                    return;
                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}

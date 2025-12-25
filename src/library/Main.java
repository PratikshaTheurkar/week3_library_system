package library;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== LIBRARY MANAGEMENT SYSTEM ===");
            System.out.println("1. Add Book");
            System.out.println("2. Register Member");
            System.out.println("3. Borrow Book");
            System.out.println("4. Return Book");
            System.out.println("5. View Books");
            System.out.println("6. View Statistics");
            System.out.println("7. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Title: ");
                    String title = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Year: ");
                    int year = sc.nextInt();
                    sc.nextLine();
                    library.addBook(new Book(isbn, title, author, year));
                    break;

                case 2:
                    System.out.print("Member ID: ");
                    String id = sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    library.registerMember(new Member(id, name));
                    break;

                case 3:
                    System.out.print("ISBN: ");
                    library.borrowBook(sc.nextLine(), input(sc));
                    break;

                case 4:
                    System.out.print("ISBN: ");
                    String rIsbn = sc.nextLine();
                    System.out.print("Member ID: ");
                    String rMid = sc.nextLine();
                    library.returnBook(rIsbn, rMid);
                    break;

                case 5:
                    library.displayBooks();
                    break;

                case 6:
                    library.showStatistics();
                    break;

                case 7:
                    System.out.println("Thank you!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static String input(Scanner sc) {
        System.out.print("Member ID: ");
        return sc.nextLine();
    }
}

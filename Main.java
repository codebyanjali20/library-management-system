/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author anjali
 */
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {

            System.out.println("\n===== Library Management System =====");
            System.out.println("1. Add Book");
            System.out.println("2. Remove Book");
            System.out.println("3. Search Book");
            System.out.println("4. Display Books");
            System.out.println("5. Exit");

            System.out.print("Enter your choice: ");

            try {

                int choice = sc.nextInt();

                switch (choice) {

                    case 1:

                        System.out.print("Enter Book ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        if (id <= 0) {
                            System.out.println("Invalid ID.");
                            break;
                        }

                        System.out.print("Enter Book Title: ");
                        String title = sc.nextLine();

                        if (title.trim().isEmpty()) {
                            System.out.println("Title cannot be empty.");
                            break;
                        }

                        System.out.print("Enter Author Name: ");
                        String author = sc.nextLine();

                        if (author.trim().isEmpty()) {
                            System.out.println("Author name cannot be empty.");
                            break;
                        }

                        Book book = new Book(id, title, author);
                        library.addBook(book);
                        break;

                    case 2:

                        System.out.print("Enter Book ID to Remove: ");
                        int removeId = sc.nextInt();

                        library.removeBook(removeId);
                        break;

                    case 3:

                        System.out.print("Enter Book ID to Search: ");
                        int searchId = sc.nextInt();

                        library.searchBook(searchId);
                        break;

                    case 4:

                        library.displayBooks();
                        break;

                    case 5:

                        System.out.println("Thank you for using Library Management System.");
                        System.exit(0);
                        break;

                    default:

                        System.out.println("Invalid Choice.");
                }

            } catch (Exception e) {

                System.out.println("Please enter valid input.");
                sc.nextLine();
            }
        }
    }
}

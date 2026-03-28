package Day09.LibraryManagement;

import Day09.LibraryManagement.CustomException.OutOfStockException;

import java.util.Scanner;

public class TestLibrary {
    public static void main(String[] args) {
        Library l1 = new Library();
        l1.addbook();

        Scanner sc = new Scanner(System.in);

        int choice;

        do {
            System.out.println("\n1.Display Books\n2.Issue Book\n3.Return Book\n4.Find Student by ID\n5.Exit");
            System.out.print("ENTER CHOICE: ");
            choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1:
                        l1.displaylibrary();
                        break;
                    case 2:
                        System.out.print("Enter book name to issue: ");
                        l1.bookissue(sc.next());
                        break;
                    case 3:
                        System.out.print("Enter book name to return: ");
                        l1.returnbook(sc.next());
                        break;

                    case 4:
                        l1.display_bookstudent_byid();
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid Choice!");
                }
            } catch (OutOfStockException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 5);
        sc.close();
    }
}

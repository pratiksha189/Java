package Day09.LibraryManagement;

import Day09.LibraryManagement.CustomException.OutOfStockException;
import Day09.LibraryManagement.CustomException.StudentNotFoundException;

import java.util.ArrayList;
import java.util.Scanner;

public class Library {
    ArrayList<Book> bookList = new ArrayList<Book>();
    ArrayList<Student> studentList = new ArrayList<Student>();
    Scanner sc = new Scanner(System.in);

    public void addbook() {
        bookList.add(new Book(1, "ashyabhai", "cprogramming"));
        bookList.add(new Book(1, "Pratiksha", "Java"));
        bookList.add(new Book(2, "Vijay", "Python"));
        bookList.add(new Book(3, "pranita", "csharp"));
        bookList.add(new Book(2, "ruchika", "spring"));
        bookList.add(new Book(2, "akshara", "sql"));

        studentList.add(new Student(1, "Vijay"));
        studentList.add(new Student(2, "Ashish"));
        studentList.add(new Student(3, "Pratiksha"));
        studentList.add(new Student(4, "Pranay"));
        studentList.add(new Student(5, "Pranita"));
    }

    // ---------------------------------------------------------------

    public void displaylibrary() {
        for (int i = 0; i < bookList.size(); i++) {
            System.out.println(bookList.get(i));
        }
    }

    // ---------------------------------------------------------------

    public void bookissue(String book) throws OutOfStockException {
        System.out.println("Enter Student ID: ");
        int sid = sc.nextInt();
        Student borrower = null;

        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).id == sid) {
                borrower = studentList.get(i);
                break;
            }
        }

        if (borrower == null) {
            try {
                throw new StudentNotFoundException();
            } catch (StudentNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
                return;
            }
        }

        for (int i = 0; i < bookList.size(); i++) {
            if (bookList.get(i).name.equals(book)) {
                if (bookList.get(i).book_count >= 1) {
                    bookList.get(i).book_count--;
                    System.out.println("Book '" + book + "' issued to: " + borrower.getName());
                    return;
                } else {
                    throw new OutOfStockException("Book is out of stock!");
                }
            }
        }
        System.out.println("Book not found in library.");
    }

    // ---------------------------------------------------------------

    public void returnbook(String bookname) {
        for (int i = 0; i < bookList.size(); i++) {
            if (bookList.get(i).name.equals(bookname)) {
                bookList.get(i).book_count++;
                System.out.println("Book returned successfully! New count: " + bookList.get(i).book_count);
                return;
            }
        }
        System.out.println("This book does not belong to this library.");
    }

    // ---------------------------------------------------------------

    public void display_bookstudent_byid() {
        System.out.println("Enter Student ID to search: ");
        int searchId = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).id == searchId) {
                System.out.println("Student Found: " + studentList.get(i));
                found = true;
                break;
            }
        }

        if (!found) {
            try {
                throw new StudentNotFoundException();
            }
            catch (StudentNotFoundException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}

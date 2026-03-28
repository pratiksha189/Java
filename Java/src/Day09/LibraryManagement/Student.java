package Day09.LibraryManagement;

import java.util.ArrayList;
import java.util.List;

public class Student {
    int id;
    private String name;
    List<Book> issueBook;

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        this.issueBook = new ArrayList<>();
    }

    public int getId() { return id; }
    public String getName() { return name; }

    @Override
    public String toString() {
        return "Student ID: " + id + " | Name: " + name + " | issueBooks= "+ issueBook;
    }
}

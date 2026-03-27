package Day09.LibraryManagement;

public class Book {
    int book_count;
    String author;
    String name;

    public Book(int book_count, String author, String name){
      this.book_count=book_count;
      this.author=author;
      this.name=name;
    }

    public int getBook_count() {
        return book_count;
    }

    public void setBook_count(int book_count) {
        this.book_count = book_count;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "Book Count: " + book_count + " | Author: " + author + " | Title: " + name;

    }
}

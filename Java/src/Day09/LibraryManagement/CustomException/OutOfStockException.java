package Day09.LibraryManagement.CustomException;

public class OutOfStockException extends Exception {
    public OutOfStockException(String message){
        super(message);
    }
}

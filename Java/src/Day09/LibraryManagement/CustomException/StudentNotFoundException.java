package Day09.LibraryManagement.CustomException;

public class StudentNotFoundException extends Exception {
        public StudentNotFoundException(){
                super("given student is not found");
        }


}

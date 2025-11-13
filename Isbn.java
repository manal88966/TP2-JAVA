import java.util.*;

public class Isbn {
    private final String isbnNumber;

    public Isbn(String isbnNumber) {
        this.isbnNumber = isbnNumber;
    }
    public String getIsbnNumber() {
        return isbnNumber;
    }

    @Override
    public String toString() {
        return "Isbn{" +
                "isbnNumber='" + isbnNumber + '\'' +
                '}';
    }
    
}

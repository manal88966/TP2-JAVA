import java.util.*;

public class Loan {
    
    private Book book;
    private Email borrower;
    private Date loanDate;
    private Date returnDate;

    public Loan(Book book, Email borrower, Date loanDate, Date returnDate) {
        this.book = book;
        this.borrower = borrower;
        this.loanDate = loanDate;
        this.returnDate = returnDate;
    }

    public Book getBook() {
        return book;
    }

    public Email getBorrower() {
        return borrower;
    }

    public Date getLoanDate() {
        return loanDate;
    }

    public Date getReturnDate() {
        return returnDate;
    }

    @Override
    public String toString() {
        return "Loan{" +
                "book=" + book +
                ", borrower=" + borrower +
                ", loanDate=" + loanDate +
                ", returnDate=" + returnDate +
                '}';
    }





}

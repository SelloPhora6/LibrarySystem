package librarymanagementsystem;


import java.time.LocalDate;

public class Loan {
	private Book book;
	private Member member;
    private	int duration;
	private LocalDate borrowDate;
	private boolean returned;

// Constructors for Loans
	public Loan() {}


	public Loan(Book book, Member member, int duration) {
		this.book=book;
		this.member= member;
		this.duration = duration;
	}
	// Methods

	public void displayLoanInfo() {
	}

	public Book getBook() {
		return this.book;
	}

	public Member getMember() {
		return member;
	}
	public int getDuration() {
		return duration;
	}

	public boolean isReturned() {
		return returned;
	}
	 //TODO:  calculate the due date from the borrow time and DURATIONS
	public void dueDate(){};
}

//not sure if  I should just take the title of the book being borrowed and use it  for the loan 
//Or take the whole Book object as an argument for the loan
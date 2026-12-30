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
	public Loan(String title ,int duration) {
		bookTitle=title;
	     this.duration=duration;

	}

	public Loan(Book book, Member member, int duration) {
		this.book=book;
		this.member= member;
		this.duration = duration;
	}
	// Methods

	  public void borrowBook(){

		/*AI SUGGESTION TO CONSIDER
		On your design question (title vs. Book object):
Passing the whole Book object is generally better here. You already look the book up inside borrowBook() anyway, and with a Book reference you can call isAvailable(), mark it unavailable, and set the loanee directly without re-searching by title. Searching by title also has the duplicate-title ambiguity problem. But if you keep the title-based approach,
 at minimum fix the inverted null check and store the lookup result in a variable.
		 */

		  //check if the book exist
		  Book book  = library.searchBooks(bookTitle);
		  if(book==null) {
			  System.out.println("Book not found in the Library Database");
		  }else{
			 //check if the book is available for borrow;
			 if(book.isAvailable()) {
				  System.out.println("Book is available for borrow, please return it after  : "+duration +" days");
				  //TODO : record the loanee.Change the state is avail after borrow

			 }else{
				 System.out.println("Book is not available to borrow.");
			 }
			 
		  }
		  
		  }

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
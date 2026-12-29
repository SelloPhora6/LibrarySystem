package librarymanagementsystem;
import librarymanagementsystem.Library;

public class Loan {
	private Library library = new Library();
private String bookTitle;
private String loanee; //Might use it to track who borrowed the book ;
private	int duration;
	
// Constructors for Loans
	public Loan() {}
	public Loan(String title ,int duration) {
		bookTitle=title;
	     this.duration=duration;
		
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
			  System.out.println("Book not found in the Libary Database");
		  }else{
			 //check if the book is available for borrow;
			 if(book.isAvailable()==true) {	 
				  System.out.println("Book is available for borrow, please return it after  : "+duration +" days");
				  //TODO : record the loanee.Change the state is avail after borrow

			 }else{
				 System.out.println("Book is not available to borrow.");
			 }
			 
		  }
		  
		  }
	 /* public void returnBook(){Book.isA=false}*/
}

//not sure if  I should just take the title of the book being borrowed and use it  for the loan 
//Or take the whole Book object as an argument for the loan
package librarymanagementsystem;
import librarymanagementsystem.Library;

public class Loan {
    
private String bookTitle;
private String loanee; //Might use it to track who borrowed the book ;
private	int Duration;
	
// Constructors for Loans
	public Loan() {}
	public Loan(String title ,int duration) {
		bookTitle=title;
	  Duration=duration;
		
	};
	 // Methods

	  public void borrowBook(){
		  //check if the book exist
		  if(Library.searchBooks(bookTitle)!=null) {
			  System.out.println("Book not found in the Libary Database");
		  }else {
			  //if the book exist, store it .
			 Book book= Library.searchBooks(bookTitle);
			   
			 //check if the book is available for borrow;
			 if(book.isAvailable()==true) {	 
				  System.out.println("Book is available for borrow, please return it after  : "+Duration +" days");
				  
			 }
			 
		  }
		  
		  }
	 /* public void returnBook(){Book.isA=false}*/
}

//not sure if  I should just take the title of the book being borrowed and use it  for the loan 
//Or take the whole Book object as an argument for the loan
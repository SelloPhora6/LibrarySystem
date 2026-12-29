package librarymanagementsystem;
import java.util.ArrayList;
import java.util.Scanner;

public class Library {
  // attributes
  private  ArrayList<Book> Books  = new ArrayList<>();
  private   ArrayList<Member> Members = new ArrayList<>();
  private Scanner input = new Scanner(System.in);
  
  public Library() {
  }

  // methods
  public void addBook() {

    System.out.println("Please enter name of book");
    String name = input.nextLine();
    System.out.println("Please enter  author name : ");
    String author = input.nextLine();
    System.out.println("Please enter isbn...");
    String isbn = input.nextLine();

    Book book = new Book(name, author, isbn);
    // adding it to the list of books
    Books.add(book); 
    //Display details of book
    
    book.displayInfo();
    
  }
    //TODO: add a feedback to show that a member is added.

  public void addMember() {
    System.out.println("Please enter name of member");
    String name = input.nextLine();
    System.out.println("Please enter  Id Member : ");
    String id = input.nextLine();

    Member member = new Member(name, id);
    Members.add(member);
    
    
  }

  //Loan options
    //TODO:Try to pass a member as a param to know who borrows.
  public void loanOptions() {
      boolean blnContinue = true;

      while (blnContinue) {
	      System.out.println("What action would you like to perform : " + '\n' +"1: Borrow book "
	          + '\n' + "2: Return book " + '\n'+ "3: Exit loan options. ");

	      String option = input.nextLine();

	      switch (option) {
	        case "1":
	        System.out.print("Enter the book title :" );
	        String title = input.nextLine();
            System.out.print("For how many days will you have the book : " );
            //TODO: make sure to check if duration is greater than zero
	        int duration =Integer.parseInt(input.nextLine());
           //TODO: Take record of the loanee//take name as constructor for loan.
	        Loan loan= new Loan(title,duration);  //don't know if it should have static methods or how I will take the names of the loanee
	        loan.borrowBook();
	          break;
	        case "2":

                //TODO: write the code for returning book
	           break;
               case "3":
                  System.out.println("Goodbye...");
                  blnContinue= false;

                  break;
	        default:
                blnContinue=false;
	      }
     }
  }
  //TODO:search member function

  //TODO: make title to be stored as lowercase so to make search easy and valid.
  public  Book searchBooks(String title) {
     for(Book b:Books) {
         if (b.getName().equals(title)) {
             return b;
         }
     }
     return null;
  }

  public void listAllBooks() {
    
    for(Book b:Books){
      b.displayInfo();
    }
  }
}

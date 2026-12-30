package librarymanagementsystem;
import java.util.ArrayList;
import java.util.Scanner;

public class Library {
  // attributes
  private ArrayList<Book> Books  = new ArrayList<>();
  private ArrayList<Member> Members = new ArrayList<>();
  private ArrayList<Loan> Loans= new ArrayList<>();
  private Scanner input = new Scanner(System.in);
  
  public Library() {
  }

  // methods
  public void addBook() {

    System.out.println("Please enter name of book");
    String name = input.nextLine().toLowerCase();
    System.out.println("Please enter  author name : ");
    String author = input.nextLine().toLowerCase();
    System.out.println("Please enter isbn...");
    String isbn = input.nextLine();
 //create the book object and store it in the arraylist
    Book book = new Book(name, author, isbn);
    // adding it to the list of books
    Books.add(book); 
    //Display details of book
    book.displayInfo();
    
  }
  public void addMember() {
    System.out.println("Please enter name of member");
    String name = input.nextLine().toLowerCase();
    System.out.println("Please enter  Id Member : ");
    String id = input.nextLine();
    Member member = new Member(name, id);
    Members.add(member);
    //display member info
      member.displayMember();
    
  }

  //Loan options
    //TODO:Try to pass a member as a param to know who borrows.
  public void loanOptions() {
      boolean blnContinue = true;
      int duration = 0;
      while (blnContinue) {
	      System.out.println("What action would you like to perform : " + '\n' +"1: Borrow book "
	          + '\n' + "2: Return book " + '\n'+ "3: Exit loan options. ");

	      String option = input.nextLine();

	      switch (option) {
	        case "1":
	        System.out.print("Enter the book title :" );
	        String title = input.nextLine().toLowerCase();
            System.out.print("For how many days will you have the book : " );
            //making sure the loan time in days is greater than zero
	        int temp = Integer.parseInt(input.nextLine());
            if(temp>0){
                duration= temp;
            }else{
                System.out.print("re enter duration, make sure its greater than 0 " );
                duration=Integer.parseInt(input.nextLine());
            }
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

  public  Book searchBooks(String title) {
     for(Book b:Books) {
         if (b.getName().equals(title)) {
             return b;
         }
     }
     return null;
  }
  //function to find member using id
  public Member  findMember(String id){
      for(Member member:Members){
          if(member.getId().equals(id)){
              return member;
          }
      }
      return  null;
  }

  //find an active loan
    public Loan findActiveLoan(Book book){
      for(Loan loan:Loans){
          //if this loan has this book then the return loan
          if(loan.getBook().equals(book)){
              return loan;
          }
      }
      return null;

    }


  //helper functions

  public void listAllBooks() {
      for(Book b:Books){
          b.displayInfo();
      }
  }
  public void listAllMembers(){
      for(Member member:Members){
          member.displayMember();
      }
  }
  public  void listLoans(){
      for(Loan loan:Loans){
          loan.displayLoanInfo();
      }
  }

  private Loan createLoan(Book book,Member member,int duration){
      Loan loan= new Loan(book,member,duration);
      return loan;

      //TODO:  create instances of the classes that are params of the Loan class
  }
  private boolean returnLoan(Loan loan){
      //when returning update the "return" attribute
      //TODO: update the status of the loan
      return true;
  }
}

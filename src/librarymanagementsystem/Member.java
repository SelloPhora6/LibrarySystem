package librarymanagementsystem;

import java.util.ArrayList;

public class Member {
  private String name;
  private String id;
  private int borrowedBooks;
  private ArrayList<Book> books = new ArrayList<>();


  //TODO: validate the members name and id
  public Member(String name, String id) {
    this.name = name;
   this.id = id;
  }
  public Member(){}
  // getter and setters  
  public String getName() {
	return name;
  }
  public String getId() {
	return id;
  }
  public void setName(String name){
    this.name=name;
  }
  public void setId(String id){this.id =id;}
  //get the number of borrowed books
  public int getBorrowedBooks() {
	return borrowedBooks;
  }
  
  //will use to see the list of the borrowed books.
  public ArrayList<Book> getBooks() {
	return books;
  }
  
/*TODO: member borrow/return books
         Increment count for borrowed books.
 Summary: The core problem is that Member is a stub —
 books is null and never populated,
  borrowedBooks never changes,
   and there's no borrow/return method or member lookup.
   The class can't currently participate in the loan flow at all.
    books must be initialized (not null), and you need methods that actually mutate it
  and keep borrowedBooks in sync.
 */
 }

  


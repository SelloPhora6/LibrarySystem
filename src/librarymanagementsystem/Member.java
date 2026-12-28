package librarymanagementsystem;

import java.util.ArrayList;

public class Member {
  private String name;
  private String id;
  private int borrowedBooks;
  private ArrayList<Book> books = null;

  public Member(String name, String memId) {
    this.name = name;
    id = memId;
  }
  public Member(){}
  // getter and setters  
  public String getName() {
	return name;
  }
  
  public String getId() {
	return id;
  }
  //get the number of borrowed books
  public int getBorrowedBooks() {
	return borrowedBooks;
  }
  
  //will use to see the list of the borrowed books.
  public ArrayList<Book> getBooks() {
	return books;
  }
  

 }

  


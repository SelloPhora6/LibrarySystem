package librarymanagementsystem;

import java.util.ArrayList;
import java.util.Scanner;

public class Library {
  // attributes

  private ArrayList<Book> Books  = new ArrayList<>();
  private ArrayList<Member> Members = new ArrayList<>();

  public Library() {
  };

  // methods
  public void addBook() {
    Scanner input = new Scanner(System.in);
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

  public void addMember() {
    Scanner input = new Scanner(System.in);
    System.out.println("Please enter name of member");
    String name = input.nextLine();
    System.out.println("Please enter  Id Member : ");
    String id = input.nextLine();

    Member member = new Member(name, id);
    Members.add(member);
    
    
  }

  public Book searchBooks(String title) {
     for(Book b:Books){
       if(b.getName()==title){return b;}
       else{return null;}
     }
     return null;
  }

  public void listAllBooks() {
    
    for(Book b:Books){
      b.displayInfo();
    }
  }
}

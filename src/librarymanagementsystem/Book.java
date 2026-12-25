package librarymanagementsystem;
import java.util.*;
public class Book {

  // Variables
  private String name;
  private String author;
  private String isbn;
  private boolean isBorrowed = false;
  // A constructor with parameters to create a book

  public Book(String name, String author, String isbn) {
    this.name = name;
    this.author = author;
    this.isbn = isbn;
    
  };
  public Book(){};

  // getters and setters
  public void setName(String name) {
    this.name = name;
  }

  public void setAuthor(String author) {
    this.author = isbn;
  }

  public String getName() {
    return name;
  }

  public String getAuthor() {
    return author;
  }

  public String  getIsb(){return isbn;}

 
  public boolean isAvailable(){return isBorrowed;}
  public  void displayInfo(){
        System.out.println("----Book Info----");
        System.out.println("Title : " + name);
        System.out.println("Author : "+author);
        System.out.println("ISBN : "+ isbn);
  }
}

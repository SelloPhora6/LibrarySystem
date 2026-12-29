package librarymanagementsystem;

import java.nio.file.FileSystemNotFoundException;

public class Book {

  // Variables
  private String name;
  private String author;
  private String isbn;
  private  boolean available = true;
  // A constructor with parameters to create a book

  public Book(String name, String author, String isbn) {
    this.name = name;
    this.author = author;
    this.isbn = isbn;
    
  }
  // getters and setters
  public void setName(String name) {
    this.name = name;
  }

  public void setAuthor(String author) {
    this.author = author;
  }
  public  void setAvailability(boolean isAvail){
    available=isAvail;
}
  public String getName() {
    return name;
  }

  public String getAuthor() {
    return author;
  }

  public String  getIsbn(){return isbn;}

 
  public  boolean isAvailable(){return available;}
  public  void displayInfo(){
        System.out.println("----Book Info----");
        System.out.println("Title : " + getName());
        System.out.println("Author : "+getAuthor());
        System.out.println("ISBN : "+ getIsbn());
        System.out.println("Available : "+isAvailable());
  }
}

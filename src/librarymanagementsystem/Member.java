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
  // Methods

  public String borrowBook(Book book) {
    if (book.isAvailable() == false) {
      return "Book is unavailable... ";
    } else {
      book.borrowBook();
      books.add(book);
      borrowedBooks= books.size();

      return "Book successfully  borrowed";
    }
  }

  public void returnBook(Book book) {
    books.remove(book);
    book.returnBook();
  }
}

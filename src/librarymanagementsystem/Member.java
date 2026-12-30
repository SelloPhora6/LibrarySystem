package librarymanagementsystem;

import java.util.ArrayList;

public class Member {
  private String name;
  private String id;
  private Role role;

  //TODO: validate the members name and id
  public Member(String name, String id) {
    this.name = name;
    this.id = id;
  }

  // getter and setters  
  public String getName() {return name;}
  public String getId() {return id;}
  public Role getRole() {return role;}
  public void setRole(Role role){this.role =role;}

  //Function to display the member's info after registering.
  public void displayMember(){
      System.out.println("Member name : " + getName());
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

  


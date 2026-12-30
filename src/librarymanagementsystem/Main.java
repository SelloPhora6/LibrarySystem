package librarymanagementsystem;

import java.util.Scanner;

public class Main {
  public static void main(String[] args) {

    System.out.println("Library Management System!");
    //TODO: find a way to recognize who is using the system and then show appropriate menu;
    Scanner input = new Scanner(System.in);
    boolean blnContinue = true;
    Library library = new Library();
    while (blnContinue) {
      System.out.println("What action would you like to perform : " + "\n" + "1: Add new book "
          + "\n" + "2: Add new Member" + "\n" + "3:Loan Options" +"\n"+ "4:Exit");

      String option = input.nextLine();

      switch (option) {
        case "1":
          library.addBook();
          break;
        case "2":
          library.addMember();
          break;
        case "3":
      library.loanOptions();
      break;
        case "4":
          System.out.println("System shutdown," +
                  "Goodbye...");
          blnContinue=false;
          break;
          default:
             blnContinue=false;
      }

      // switch(input), The borrow book function might have a problem , it finds the book and does not display the correct message
      
    }
  }

 
}

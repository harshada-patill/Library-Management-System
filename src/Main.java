
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        BookDAO dao = new BookDAO();
        MemberDAO memberDAO = new MemberDAO();
        LoanDAO loanDAO = new LoanDAO();

        while (true) {
            System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add Member");
            System.out.println("4. View Members");
            System.out.println("5. Issue Book");
            System.out.println("6. Return Book");
            System.out.println("7. View Loans");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Book Name: ");
                    String name = sc.nextLine();
                    System.out.print("Author: ");
                    String author = sc.nextLine();
                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    dao.addBook(name, author, quantity);
                    break;

                case 2:
                    dao.viewBooks();
                    break;

                case 3:
                    System.out.print("Member Name: ");
                    String memberName = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Phone: ");
                    String phone = sc.nextLine();
                    memberDAO.addMember(memberName, email, phone);
                    break;

                case 4:
                    memberDAO.viewMembers();
                    break;

                case 5:
                    System.out.print("Book ID: ");
                    int bookId = sc.nextInt();
                    System.out.print("Member ID: ");
                    int memberId = sc.nextInt();
                    loanDAO.issueBook(bookId, memberId);
                    break;

                case 6:
                    System.out.print("Loan ID: ");
                    int loanId = sc.nextInt();
                    loanDAO.returnBook(loanId);
                    break;

                case 7:
                    loanDAO.viewLoans();
                    break;

                case 8:
                    System.out.println("Thank You!");
                    sc.close();
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}

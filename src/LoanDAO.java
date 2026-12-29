
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class LoanDAO {

    public void issueBook(int bookId, int memberId) {
        try {
            Connection con = DBConnection.getConnection();

            String check = "SELECT available FROM Books WHERE book_id = ?";
            PreparedStatement ps1 = con.prepareStatement(check);
            ps1.setInt(1, bookId);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next() || rs.getInt("available") <= 0) {
                System.out.println("Book Not Available!");
                con.close();
                return;
            }

            String update = "UPDATE Books SET available = available - 1 WHERE book_id = ?";
            PreparedStatement ps2 = con.prepareStatement(update);
            ps2.setInt(1, bookId);
            ps2.executeUpdate();

            String sql = "INSERT INTO Loans (book_id, member_id, issue_date, status) VALUES (?, ?, ?, 'Issued')";
            PreparedStatement ps3 = con.prepareStatement(sql);
            ps3.setInt(1, bookId);
            ps3.setInt(2, memberId);
            ps3.setDate(3, new Date(System.currentTimeMillis()));
            ps3.executeUpdate();

            System.out.println("Book Issued Successfully!");
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void returnBook(int loanId) {
        try {
            Connection con = DBConnection.getConnection();

            String check = "SELECT book_id FROM Loans WHERE loan_id = ? AND status = 'Issued'";
            PreparedStatement ps1 = con.prepareStatement(check);
            ps1.setInt(1, loanId);
            ResultSet rs = ps1.executeQuery();

            if (!rs.next()) {
                System.out.println("Invalid Loan ID!");
                con.close();
                return;
            }

            int bookId = rs.getInt("book_id");

            String updateLoan = "UPDATE Loans SET return_date = ?, status = 'Returned' WHERE loan_id = ?";
            PreparedStatement ps2 = con.prepareStatement(updateLoan);
            ps2.setDate(1, new Date(System.currentTimeMillis()));
            ps2.setInt(2, loanId);
            ps2.executeUpdate();

            String updateBook = "UPDATE Books SET available = available + 1 WHERE book_id = ?";
            PreparedStatement ps3 = con.prepareStatement(updateBook);
            ps3.setInt(1, bookId);
            ps3.executeUpdate();

            System.out.println("Book Returned Successfully!");
            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewLoans() {
        try {
            Connection con = DBConnection.getConnection();

            String sql = "SELECT Loans.loan_id, Books.book_name, Members.member_name, Loans.issue_date, Loans.return_date, Loans.status FROM Loans JOIN Books ON Loans.book_id = Books.book_id JOIN Members ON Loans.member_id = Members.member_id";

            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                System.out.println(
                    rs.getInt("loan_id") + " | " +
                    rs.getString("book_name") + " | " +
                    rs.getString("member_name") + " | " +
                    rs.getDate("issue_date") + " | " +
                    rs.getDate("return_date") + " | " +
                    rs.getString("status")
                );
            }

            con.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

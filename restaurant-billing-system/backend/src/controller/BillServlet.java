import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

@WebServlet("/bill")
public class BillServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        HttpSession session = request.getSession();
        double totalAmount = (double) session.getAttribute("totalAmount");
        
        try (Connection conn = DBConnection.getConnection()) {
            String insertBillSQL = "INSERT INTO bills (total_amount, date) VALUES (?, NOW())";
            PreparedStatement pstmt = conn.prepareStatement(insertBillSQL);
            pstmt.setDouble(1, totalAmount);
            pstmt.executeUpdate();
            
            String selectBillSQL = "SELECT LAST_INSERT_ID() AS bill_id";
            ResultSet rs = pstmt.executeQuery(selectBillSQL);
            int billId = 0;
            if (rs.next()) {
                billId = rs.getInt("bill_id");
            }
            
            JsonObject jsonResponse = new JsonObject();
            jsonResponse.addProperty("billId", billId);
            jsonResponse.addProperty("totalAmount", totalAmount);
            out.print(new Gson().toJson(jsonResponse));
        } catch (SQLException e) {
            e.printStackTrace();
            response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
            out.print("{\"error\":\"Unable to generate bill.\"}");
        } finally {
            out.close();
        }
    }
}
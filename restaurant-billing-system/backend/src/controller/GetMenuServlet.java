import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import com.google.gson.Gson;
import backend.src.dao.MenuDao;
import backend.src.model.MenuItem;

@WebServlet("/GetMenuServlet")
public class GetMenuServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        
        MenuDao menuDao = new MenuDao();
        List<MenuItem> menuItems = menuDao.getAllMenuItems();
        
        Gson gson = new Gson();
        String json = gson.toJson(menuItems);
        
        out.print(json);
        out.flush();
    }
}
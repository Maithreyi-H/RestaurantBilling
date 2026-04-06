import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import backend.dao.MenuDao;
import backend.model.MenuItem;
import org.json.JSONObject;

@WebServlet("/addMenu")
public class AddMenuServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("name");
        String category = request.getParameter("category");
        double price = Double.parseDouble(request.getParameter("price"));

        MenuItem menuItem = new MenuItem();
        menuItem.setName(name);
        menuItem.setCategory(category);
        menuItem.setPrice(price);

        MenuDao menuDao = new MenuDao();
        boolean isAdded = menuDao.addMenuItem(menuItem);

        JSONObject jsonResponse = new JSONObject();
        if (isAdded) {
            jsonResponse.put("status", "success");
            jsonResponse.put("message", "Menu item added successfully.");
        } else {
            jsonResponse.put("status", "error");
            jsonResponse.put("message", "Failed to add menu item.");
        }

        out.print(jsonResponse.toString());
        out.flush();
    }
}
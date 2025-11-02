package Lab2.Ex1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.ArrayList;

@WebServlet(name = "DeleteTODO", urlPatterns = {"/DeleteTODO"})
public class DeleteTODO extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        ArrayList<String> tasks = (ArrayList<String>) session.getAttribute("tasks");

        if (tasks != null) {
            try {
                int index = Integer.parseInt(request.getParameter("index"));
                if (index >= 0 && index < tasks.size()) {
                    tasks.remove(index);
                    session.setAttribute("tasks", tasks);
                }
            } catch (NumberFormatException e) {
                // Invalid index, ignore
            }
        }

        response.sendRedirect("DisplayTODO");
    }
}

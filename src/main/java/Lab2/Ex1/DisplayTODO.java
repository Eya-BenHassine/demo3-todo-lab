package Lab2.Ex1;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;

@WebServlet(name = "DisplayTODO", urlPatterns = {"/DisplayTODO"})
public class DisplayTODO extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        HttpSession session = request.getSession();
        ArrayList<String> tasks = (ArrayList<String>) session.getAttribute("tasks");

        if (tasks == null) {
            tasks = new ArrayList<>();
        }

        String newTask = request.getParameter("task");
        if (newTask != null && !newTask.trim().isEmpty()) {
            tasks.add(newTask);
            session.setAttribute("tasks", tasks);
            out.println("<p>The task has been added to the list.</p>");
        }

        out.println("<h3>Last Task:</h3>");
        if (!tasks.isEmpty()) {
            out.println("<p>" + tasks.get(tasks.size() - 1) + "</p>");
        } else {
            out.println("<p>No tasks yet.</p>");
        }

        out.println("<h3>All Tasks:</h3><ul>");
        for (int i = 0; i < tasks.size(); i++) {
            out.println("<li>" + tasks.get(i) +
                    " <a href='DeleteTODO?index=" + i + "'>Delete</a></li>");
        }
        out.println("</ul>");

        out.println("<a href='index.html'>Back to Home</a>");
    }
}

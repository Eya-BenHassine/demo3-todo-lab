package Lab1.Ex2;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;
@WebServlet(name="Ex2",value="/ex2")
public class ServletEx2 extends HttpServlet{
    public void init(){
    }
    public void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<html>");
        out.println("<head>");
        out.println("<title>Servlet ServletEx2</title>");
        out.println("</head>");
        out.println("<body>");
        out.println("<form action=\"calcul\" method=\"post\">");
        out.println("<p>operator 1 <input type=\"text\" name=\"op1\" /></p>");
        out.println("<p>operator 2 <input type=\"text\" name=\"op2\" /></p>");
        out.println("<p>Addition <input type=\"radio\" name=\"operation\" value=\"add\" /></p>");
        out.println("<p>Substraction <input type=\"radio\" name=\"operation\" value=\"sub\" /></p>");
        out.println("<p>Multiplication <input type=\"radio\" name=\"operation\" value=\"multi\" /></p>");
        out.println("<p>Division <input type=\"radio\" name=\"operation\"  value=\"div\"/></p>");
        out.println(" <input type=\"submit\" value=\"Calculate\" />");
        out.println("</form>");
        out.println("</body>");
        out.println("</html>");
    }

}

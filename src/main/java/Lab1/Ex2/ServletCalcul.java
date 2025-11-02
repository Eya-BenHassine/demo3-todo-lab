package Lab1.Ex2;

import jakarta.servlet.ServletConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet("/calcul")
public class ServletCalcul extends HttpServlet {
    public void init(ServletConfig config) throws ServletException {
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String op1 = request.getParameter("op1");
        String op2 = request.getParameter("op2");
        String operation = request.getParameter("operation");
        response.setContentType("text/html");
        PrintWriter out = response.getWriter();
        double dOp1 = Double.parseDouble(op1);
        double dOp2 = Double.parseDouble(op2);
        out.println("<html>");
        out.println("<body>");
        Calculator cl = new Calculator();
        switch (operation) {
            case "add":
                out.println("the result =" + cl.addition(dOp1, dOp2));
                break;
            case "sub":
                out.println("the result =" + cl.subtraction(dOp1, dOp2));
                break;
            case "multi":
                out.println("the result =" + cl.multiplication(dOp1, dOp2));
                break;
            case "div":
                if(dOp2==0){
                    out.println("devision by zero");
                    return;
                }
                out.println("the result =" + cl.division(dOp1, dOp2));
                break;
        }


    }
}

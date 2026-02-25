import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LifecycleDemoServlet extends HttpServlet {

    // Called once
    public void init() {
        System.out.println("Servlet Initialized");
    }

    // Handles GET
    protected void doGet(HttpServletRequest req,
                         HttpServletResponse res)
                         throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        out.println("<h2>This is GET Request</h2>");
        out.println("<form method='post'>");
        out.println("Name: <input name='name'><br>"); 
        out.println("<input type='checkbox' name='skill' value='Java'>Java");
        out.println("<input type='checkbox' name='skill' value='SQL'>SQL<br>");
        out.println("<input type='checkbox' name='skill' value='HTML'>HTML<br>");
        out.println("<input type='checkbox' name='skill' value='CSS'>CSS<br>");
        out.println("<input type='checkbox' name='skill' value='JavaScript'>JavaScript<br>");
        out.println("<input type='checkbox' name='skill' value='MongoDB'>MongoDB<br>");
        out.println("<input type='checkbox' name='skill' value='Node.js'>Node.js<br>");
        out.println("<input type='checkbox' name='skill' value='React.js'>React.js<br>");
        out.println("<input type='submit'>");
        out.println("</form>");
    }

    // Handles POST
    protected void doPost(HttpServletRequest req,
                          HttpServletResponse res)
                          throws IOException {

        res.setContentType("text/html");
        PrintWriter out = res.getWriter();

        String name = req.getParameter("name");
        String skills[] = req.getParameterValues("skill");

        out.println("<h2>Welcome " + name + "</h2>");

        if(skills != null){
            out.println("Skills:<br>");
            for(String s : skills){
                out.println(s + "<br>");
            }
        }
    }

    // Called once
    public void destroy() {
        System.out.println("Servlet Destroyed");
    }
}
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class PortfolioServlet extends HttpServlet {
    //
    protected void doGet(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head><title>Dynamic Page</title></head>");
        out.println("<body>");
        out.println("<h2>Welcome to My Portfolio</h2>");
        out.println("<div style=\"display: flex; align-items: center; justify-content: space-between; gap: 20px;\">");
        out.println("<div style=\"flex: 1;\">");
        out.println("<h2>About Me</h2>");
        out.println("<p>My name is Aman Kumar Padhy, and my portfolio is a representation of all that I've learned and accomplished so far as an engineering student. I am looking forward to contribute in innovative and sustainable projects.</p>");

        out.println("</div>");
        out.println("</div>");

        
        out.println("<hr>");
        out.println("<h3>Education</h3>");
        out.println("<ul>");
        out.println("<li>Bachelor of technology in Computer science and Engineering, GIET University, 2024-2028</li>");
        out.println("</ul>");
        out.println("<hr>");
        out.println("<h3>Skills</h3>");
        out.println("<ul>");
        out.println("<li>Programming languages: Java, Python, C</li>");
        out.println("<li>Web development: HTML, CSS, JavaScript</li>");
        out.println("<li>Database management: MySQL, Oracle</li>");
        out.println("</ul>");
        out.println("<hr>");
        out.println("<h3>Projects</h3>");
        out.println("<ul>");
        out.println("<table border='1'>");
        out.println("<tr><th>slno</th><th>Project Name</th></tr>");
        out.println("<tr><td>1</td><td>A Scroll Lurking Through History</td></tr>");
        out.println("<tr><td>2</td><td>LearnEase</td></tr>");
        out.println("<tr><td>3</td><td>Portfolio Servlet</td></tr>");
        out.println("</table>");
        out.println("</ul>");
        out.println("<hr>");
        out.println("<h3>Contact Information</h3>");
        out.println("<ul>");
        out.println("<li>Email: amankumarpadhy117@gmail.com</li>");
        out.println("<li>LinkedIn: linkedin.com/in/aman</li>");
        out.println("</ul>");
        out.println("<hr>");
        out.println("<h3>Enter your details to contact me:</h3>");
        out.println("<div><form method='post' action='Form'>");
        out.println("Name: <input type='text' name='username'><br><br>");
        out.println("email: <input type='email' name='email'><br><br>");
        out.println("phone: <input type='number' name='phone'><br><br>");
        out.println("<input type='submit' value='submit'></form></div>");
        out.println("</body></html>");
    }

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String name = request.getParameter("username");
        String email = request.getParameter("email");
        String pname = request.getParameter("projectname");
        out.println("<html>");
        out.println("<head><title>Response Page</title></head>");
        out.println("<body>");

        out.println("<h2>Welcome " + name + "!</h2>");
        out.println("<p>Thank you for reaching out to me. I will get back to you as soon as possible.</p>");

        out.println("<table border='1'>");
        out.println("<tr><th>Name</th><th>Email</th></tr>");
        out.println("<tr><td>" + name + "</td><td>" + email + "</td></tr>");
        out.println("</table>");
        out.println("<br><a href='Form'>Go Back</a>");

        out.println("</body></html>");
    }
};
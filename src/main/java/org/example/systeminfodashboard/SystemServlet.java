package org.example.systeminfodashboard;

import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

import static java.lang.System.out;

@WebServlet(name = "SystemServlet", urlPatterns = "/system")
public class SystemServlet extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html;charset=UTF-8");

        String userAgent = request.getHeader("User-Agent");
        String language = request.getHeader("Accept-Language");
        String device = "PC";

        String ua = userAgent.toLowerCase();

        if (ua.contains("iphone")) {
            device = "iPhone";
        } else if (ua.contains("android")) {
            device = "Android";
        } else if (ua.contains("ipad")) {
            device = "Tablet";
        }

        LocalDateTime now = LocalDateTime.now();

        PrintWriter out = response.getWriter();

        out.println("<html>");
        out.println("<head>");
        out.println("<title>System Info</title>");
        out.println("<link href='https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css' rel='stylesheet'>");
        out.println("</head>");
        out.println("<body class='bg-light'>");

        out.println("<div class='container mt-5'>");
        out.println("<h2 class='mb-4 text-center'>Thông tin hệ thống</h2>");

        out.println("<table class='table table-bordered table-striped'>");
        out.println("<thead class='table-dark'>");
        out.println("<tr>");
        out.println("<th>Thông tin</th>");
        out.println("<th>Giá trị</th>");
        out.println("</tr>");
        out.println("</thead>");

        out.println("<tr>");
        out.println("<td>Thiết bị</td>");
        out.println("<td>" + device + "</td>");
        out.println("</tr>");

        out.println("<tbody>");
        out.println("<tr>");
        out.println("<td>User-Agent</td>");
        out.println("<td>" + userAgent + "</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>Ngôn ngữ</td>");
        out.println("<td>" + language + "</td>");
        out.println("</tr>");

        out.println("<tr>");
        out.println("<td>Thời gian Server</td>");
        out.println("<td>" + now + "</td>");
        out.println("</tr>");
        out.println("</tbody>");

        out.println("</table>");
        out.println("</div>");

        out.println("</body>");
        out.println("</html>");
    }
}
package ma.emsi.khabot.tp2;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;


@WebServlet(name = "helloServlet", value = "/hello-servlet")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        response.setContentType("text/html; charset=UTF-8");
        String lienChat = response.encodeURL(request.getContextPath() + "/index.xhtml");
        try (PrintWriter out = response.getWriter()) {
            out.println("<!DOCTYPE html>");
            out.println("<html lang=\"fr\">");
            out.println("<head><meta charset=\"UTF-8\"><title>Test serveur - TP 2 Khabot</title></head>");
            out.println("<body>");
            out.println("<h1>TP 2 Khabot</h1>");
            out.println("<p>Test du serveur réussi : cette réponse est générée par HelloServlet.</p>");
            out.println("<p>L'application Jakarta EE est déployée et la servlet répond correctement.</p>");
            out.println("<p><a href=\"" + lienChat + "\">Ouvrir le chat JSF</a></p>");
            out.println("</body></html>");
        }
    }
}

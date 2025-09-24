package main.core;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Front Controller de notre mini framework.
 * Toutes les requêtes HTTP passent par ce Servlet,
 * qui agit comme un routeur.
 */
public class FrontServlet extends HttpServlet {

    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String method = request.getMethod();   // GET, POST, PUT, DELETE
        String path = request.getPathInfo();  // ex: /hello, /login

        System.out.println("[Framework] Requête reçue: " + method + " " + path);

        if (path == null || "/".equals(path)) {
            response.getWriter().println("[Framework] Accueil - aucune route définie.");
        } 
        else if ("/hello".equals(path)) {
            response.getWriter().println("[Framework] Hello World depuis le framework !");
        } 
        else {
            response.sendError(HttpServletResponse.SC_NOT_FOUND,
                               "[Framework] Route " + path + " non trouvée.");
        }
    }
}

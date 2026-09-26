package org.aguzman.apiservlet.webapp.form;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@WebServlet("/registro")
public class FormServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setContentType("text/html");
        // Recibiendo parametro de Formulario, no URL.
        // Los name son los nombres de parametros
        // El id es para hacer un enlace por el lado del Cliente
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String email= req.getParameter("email");
        String pais = req.getParameter("pais");
        String[] lenguajes = req.getParameterValues("lenguajes");
        String[] roles = req.getParameterValues("roles");
        String idioma = req.getParameter("idioma");
        boolean habilitar = req.getParameter("habilitar") != null
                && req.getParameter("habilitar").equals("on");
        String secreto = req.getParameter("secreto");
        List<String> errores = new ArrayList<>();
        if (username == null || username.isBlank()) {
            errores.add("el username es requerido!");
        }
        if (password == null || password.isBlank()){
            errores.add("el password es requerido!");
        }
        if (email == null || !email.contains("@")){
            errores.add("el email es requerido y debe tener un formato de correo.");
        }
        if (pais == null || pais.equals("") || pais.equals(" ")){
            errores.add("el pais es requerido!");
        }
        if(lenguajes == null || lenguajes.length == 0){
            errores.add("debe seleccional al menos un lenguaje de programación!");
        }
        if(roles == null || roles.length == 0){
            errores.add("debe seleccional al menos un rol!");
        }
        if(idioma==null){
            errores.add("debe seleccionar un idioma!");
        }
        if(errores.isEmpty()) {
            boolean ok = false;
            try {
                ok = establecerConexionJDBC(username, password, email, pais, lenguajes, roles, idioma);
            } catch (SQLException ignored) {

            }
            try (PrintWriter out = resp.getWriter()) {
                out.println("<!DOCTYPE html>");
                out.println("<html>");
                out.println("    <head>");
                out.println("        <meta charset=\"UTF-8\">");
                out.println("        <title>Resultado Form</title>");
                out.println("    <style>");
                out.println("      body {");
                out.println("        font-family: Arial, sans-serif;");
                out.println("        background-image: url('https://wallpapers.com/images/featured/1920-x-1080-hd-1qq8r4pnn8cmcew4.webp');");
                out.println("        background-size: cover;");
                out.println("        background-repeat: no-repeat;");
                out.println("        background-position: center;");
                out.println("        min-height: 100vh;");
                out.println("        margin: 0;");
                out.println("      }");
                out.println("      .contenedor {");
                out.println("        max-width: 600px;");
                out.println("        margin-top: 10px;");
                out.println("        margin-bottom: 40px;");
                out.println("        margin-left: auto;");
                out.println("        margin-right: auto;");
                out.println("        padding: 0px  30px ;");
                out.println("        background-color: #f9f9f9;");
                out.println("        border: 2px solid #cccccc;");
                out.println("        border-radius: 16px;");
                out.println("        box-shadow: 0 0 10px rgba(0,0,0,0.1);");
                out.println("        transition: all 0.3s ease;");
                out.println("        min-height: 800px;");
                out.println("      }");
                out.println(".exito {");
                out.println("  background-color: #4caf50;");
                out.println("  color: white;");
                out.println("  font-size: 14px;");
                out.println("  text-align: center;");
                out.println("  text-transform: uppercase;");
                out.println("  margin-top: -15px;");
                out.println("  margin-bottom: 15px;");
                out.println("  padding: 10px 14px;");
                out.println("  list-style: none;");
                out.println("  border-radius: 6px;");
                out.println("  text-shadow: 1px 1px 3px #000;");
                out.println("  position: relative;");
                out.println("  animation: fadeIn 0.6s ease-in-out;");
                out.println("}");
                out.println("@keyframes fadeIn {");
                out.println("  from { opacity: 0; transform: translateY(-6px); }");
                out.println("  to   { opacity: 1; transform: translateY(0); }");
                out.println("}");
                out.println(".errores {");
                out.println("    background-color: #f44336;");
                out.println("    color: white;");
                out.println("    font-size: 14px;");
                out.println("    text-align: center;");
                out.println("    text-transform: uppercase;");
                out.println("    margin-top: -15px;");
                out.println("    margin-bottom: 15px;");
                out.println("    padding: 12px 16px;");
                out.println("    list-style: none;");
                out.println("    border-radius: 6px;");
                out.println("    text-shadow: 1px 1px 3px #000;");
                out.println("    position: relative;");
                out.println("    animation: fadeIn 0.6s ease-in-out;");
                out.println("}");
                out.println("      .contenedor:hover {");
                out.println("        box-shadow: 0 12px 24px rgba(0, 0, 0, 0.2);");
                out.println("        transform: translateY(-5px);");
                out.println("      }");
                out.println("      .scroll-area {");
                out.println("        max-height: 600px;");
                out.println("        overflow-y: auto;");
                out.println("        padding-right: 5px;");
                out.println("        text-align: left;");
                out.println("      }");
                out.println("      h1 { color: white; text-align: center; text-transform: uppercase; font-size: 25px;margin-top: 40px; margin-bottom: 20px; }");
                out.println("      ul { list-style: none; padding: 0; }");
                out.println("      li {");
                out.println("        display: flex;");
                out.println("        justify-content: flex-start;");
                out.println("        gap: 6px;");
                out.println("        padding: 12px 0;");
                out.println("        border-bottom: 1px solid #eee;");
                out.println("      }");
                out.println("      .subitem {");
                out.println("        border-bottom: none;");
                out.println("        padding: 1px 0;");
                out.println("        font-size: 16px;");
                out.println("        color: #333;");
                out.println("      }");
                out.println("      .subitem2 {");
                out.println("        border-bottom: none;");
                out.println("        padding: 2px 0;");
                out.println("        font-size: 20px;");
                out.println("        color: red;");
                out.println("      }");
                out.println("      .link-volver {");
                out.println("        color: blue;");
                out.println("        font-size: 18px;");
                out.println("        font-weight: bold;");
                out.println("        text-decoration: none;"); // quita subrayado (opcional)
                out.println("      }");
                out.println("      .link-volver:hover {");
                out.println("        text-decoration: underline;"); // efecto al pasar el mouse
                out.println("      }");
                out.println("      @media (max-width: 600px) {");
                out.println("        .contenedor {");
                out.println("          width: 90%;");
                out.println("          padding: 24px 20px;");
                out.println("        }");
                out.println("        img {");
                out.println("          width: 100%;");
                out.println("          height: auto;");
                out.println("        }");
                out.println("      }");
                out.println("    </style>");
                out.println("    </head>");
                out.println("    <body>");
                out.println("    <h1>Resultado Form</h1>");
                out.println("     <div class=\"contenedor\">");
                out.println("        <div class=\"scroll-area\">");
                if (ok) {
                    out.println("    <ul class=\"exito\">");
                    out.println("      <li>Los datos han sido persistidos en la Base de Datos Exitosamente!.</li>");
                    out.println("    </ul>");
                }else{
                    out.println("    <ul class=\"errores\">");
                    out.println("      <li>No se pudo guardar en la base de datos. Intenta de nuevo más tarde.</li>");
                    out.println("    </ul>");
                }
                out.println("         <ul>");
                out.println("          <li><strong>Usuario:</strong> " + username + "</li>");
                //out.println("          <li><strong>Password:</strong>" + password + "</li>");
                out.println("          <li><strong>Email:</strong> " + email + "</li>");
                out.println("          <li><strong>Pais:</strong> " + pais + "</li>");
                out.println("          <li><strong style='margin-bottom: 4px; display: inline-block;'>Lenguajes:</strong> <ul style='padding-left: 16px; margin: 0;'>");
                Arrays.asList(lenguajes).forEach(lenguaje -> {
                    out.println("<li class='subitem'>- <em>" + lenguaje + "</em></li>");
                });
                out.println("          </ul></li>");
                out.println("          <li><strong style='margin-bottom: 4px; display: inline-block;'>Roles:</strong> <ul style='padding-left: 16px; margin: 0;'> ");
                Arrays.asList(roles).forEach(rol -> {
                    out.println("<li class='subitem'>- <em>" + rol + "</em></li>");
                });
                out.println("          </ul></li>");
                out.println("          <li><strong>Idioma:</strong> " + idioma + "</li>");
                out.println("          <li><strong>Habilitado:</strong> " + habilitar + "</li>");
                out.println("          <li><strong>Secreto:</strong> " + secreto + "</li>");
                out.println("         </ul>");
                out.println("        </div>");
                out.println("         <p><a href=\"index.jsp\" class=\"link-volver\">Volver al formulario</a></p>");
                out.println("     </div>");
                out.println("    </body>");
                out.println("</html>");

            }
        }else{
//                errores.forEach(error -> {
//                    out.println("      <li class='subitem2'>- <em>"+error+"</em></li>");});
//                out.println("          <p><a href=\"/webapp-formFC/index.jsp\" class=\"link-volver\">volver</a></p>");
                // La idea es que en el else no haya ningun codigo html y redireccionar
            req.setAttribute("errores", errores);
            getServletContext().getRequestDispatcher("/index.jsp").forward(req,resp);
        }
    }

    private static boolean establecerConexionJDBC(
            String username, String password, String email, String pais,
            String[] lenguajes, String[] roles, String idioma) throws SQLException {
            Connection conn = null;
        try {
            conn = ConexionBd.obtenerConexion();
            conn.setAutoCommit(false);
            String sqlCliente =
                    "INSERT INTO clientes(username, password, email, pais) VALUES (?,?,?,?)";
            int idCliente;
            try (PreparedStatement ps = conn.prepareStatement(sqlCliente, java.sql.Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, username);
                ps.setString(2, password);
                ps.setString(3, email);
                ps.setString(4, pais);
                if (ps.executeUpdate() == 0) throw new SQLException("No se insertó cliente");

                try (ResultSet rs = ps.getGeneratedKeys()) {
                    if (!rs.next()) throw new SQLException("Sin id generado");
                    idCliente = rs.getInt(1);
                }
            }
            if (lenguajes != null) {
                String sqlLeng = "INSERT INTO relacionClienteLenguajes(idCliente, lenguajeDeProgramacion) VALUES(?,?)";
                try (PreparedStatement ps = conn.prepareStatement(sqlLeng)) {
                    for (String leng : lenguajes) {
                        ps.setInt(1, idCliente);
                        ps.setString(2, leng);
                        ps.executeUpdate();
                    }
                }
            }
            if (roles != null) {
                String sqlRol = "INSERT INTO relacionClienteRoles(idCliente, rol) VALUES(?,?)";
                try (PreparedStatement ps = conn.prepareStatement(sqlRol)) {
                    for (String rol : roles) {
                        ps.setInt(1, idCliente);
                        ps.setString(2, rol);
                        ps.executeUpdate();
                    }
                }
            }
            String sqlIdi = "INSERT INTO relacionClienteIdioma(idCliente, idioma) VALUES(?,?)";
            try (PreparedStatement ps = conn.prepareStatement(sqlIdi)) {
                ps.setInt(1, idCliente);
                ps.setString(2, idioma);
                ps.executeUpdate();
            }
            conn.commit();
            return true;

        } catch (SQLException e) {
            if(conn != null){
                conn.rollback();
            }
            return false;
        } finally {
            if (conn != null) {
                try { conn.close(); }
                catch (SQLException ignored) {
                }
            }
        }
    }

}

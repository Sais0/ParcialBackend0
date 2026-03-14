package com.mycompany.parcialbackend0.servlets;

import com.mycompany.parcialbackend0.modelo.Reserva;
import com.mycompany.parcialbackend0.logica.GestorReservas;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "CrearReserva", urlPatterns = {"/CrearReserva"})
public class CrearReserva extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Obtenemos los datos del formulario
        String nombre = request.getParameter("nombre");
        String fecha = request.getParameter("fecha");
        String espacio = request.getParameter("espacio");
        String duracionStr = request.getParameter("duracion");

        response.setContentType("text/html;charset=UTF-8");
        PrintWriter out = response.getWriter();

        // Validación de campos vacíos
        if (nombre == null || nombre.isEmpty() || fecha == null || fecha.isEmpty() || 
            espacio == null || espacio.isEmpty() || duracionStr == null || duracionStr.isEmpty()) {
            out.println("<html><body>");
            out.println("<script>alert('Error: Todos los campos son obligatorios.'); history.back();</script>");
            out.println("</body></html>");
            return;
        }

        try {
            int duracion = Integer.parseInt(duracionStr);

            // Creamos el objeto de la reserva
            Reserva nuevaReserva = new Reserva(0, nombre, fecha, espacio, duracion);

            // Usamos la Lógica para guardar en la base de datos
            GestorReservas gestor = new GestorReservas();
            boolean exito = gestor.registrarReserva(nuevaReserva);

            // Enviamos la respuesta al cliente confirmando la reserva
            out.println("<html><body>");
            if (exito) {
                out.println("<h2>¡Reserva Confirmada!</h2>");
                out.println("<p>Usuario: " + nombre + "</p>");
                out.println("<p>Fecha: " + fecha + "</p>");
                out.println("<p>Espacio: " + espacio + "</p>");
                out.println("<p>Duracion: " + duracion + " horas</p>");
                out.println("<br>");
                out.println("<a href='index.html'>Volver al inicio</a> | <a href='ListaReservasServlet'>Ver todas las reservas</a>");
            } else {
                out.println("<h2>Error interno al guardar la reserva en la base de datos.</h2>");
                out.println("<a href='index.html'>Intentar de nuevo</a>");
            }
            out.println("</body></html>");

        } catch (NumberFormatException e) {
            out.println("<html><body>");
            out.println("<script>alert('Error: La duración debe ser un número válido.'); history.back();</script>");
            out.println("</body></html>");
        }
    }
}
package com.mycompany.parcialbackend0.servlets;

import com.mycompany.parcialbackend0.logica.GestorReservas;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "EliminarReserva", urlPatterns = {"/EliminarReserva"})
public class EliminarReserva extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        //Obtener el ID de la reserva que enviamos desde el botón del formulario oculto
        String idStr = request.getParameter("idReserva");
        
        if (idStr != null && !idStr.isEmpty()) {
            try {
                int id = Integer.parseInt(idStr);
                
                // Usar la lógica para eliminarla de la base de datos MySQL
                GestorReservas gestor = new GestorReservas();
                gestor.eliminarReserva(id);
                
            } catch (NumberFormatException e) {
                System.out.println("Error: El ID recibido no es válido.");
            }
        }
        
        //Redirigir al usuario de vuelta a la lista actualizada
        response.sendRedirect("ListaReservasServlet");
    }
}
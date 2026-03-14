package com.mycompany.parcialbackend0.servlets;

import com.mycompany.parcialbackend0.logica.GestorReservas;
import com.mycompany.parcialbackend0.modelo.Reserva;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "ListaReservas", urlPatterns = {"/ListaReservas"})
public class ListaReservas extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        // Obtenemos los datos desde MySQL
        GestorReservas gestor = new GestorReservas();
        List<Reserva> listaReservas = gestor.obtenerReservas();
        
        // Pasamos la lista al archivo JSP
        request.setAttribute("lista", listaReservas);
        
        // Redirigimos al JSP para que dibuje la tabla
        request.getRequestDispatcher("reservas.jsp").forward(request, response);
    }
}
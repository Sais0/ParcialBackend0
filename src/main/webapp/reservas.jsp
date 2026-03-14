<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@page import="java.util.List, com.mycompany.parcialbackend0.modelo.Reserva"%>
<!DOCTYPE html>
<html>
    <head>
        <title>Lista de Reservas</title>
        <style>table, th, td { border: 1px solid black; border-collapse: collapse; padding: 8px; }</style>
    </head>
    <body>
        <h2>Reservas Actuales</h2>
        <table>
            <tr>
                <th>Usuario</th><th>Fecha</th><th>Espacio</th><th>Duración</th><th>Acción</th>
            </tr>
            <% 
                // Se recibe la lista y se recorre para crear la tabla
                List<Reserva> lista = (List<Reserva>) request.getAttribute("lista");
                if (lista != null) {
                    for (Reserva r : lista) { 
            %>
            <tr>
                <td><%= r.getNombre() %></td>
                <td><%= r.getFecha() %></td>
                <td><%= r.getEspacio() %></td>
                <td><%= r.getDuracion() %> h</td>
                <td>
                    <form action="EliminarReserva" method="POST">
                        <input type="hidden" name="idReserva" value="<%= r.getId() %>">
                        <button type="submit">Eliminar</button>
                    </form>
                </td>
            </tr>
            <% } } %>
        </table>
        <br><a href="index.html">Volver</a>
    </body>
</html>
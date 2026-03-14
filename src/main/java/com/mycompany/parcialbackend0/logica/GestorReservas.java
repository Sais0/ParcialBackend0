package com.mycompany.parcialbackend0.logica;

import com.mycompany.parcialbackend0.modelo.Reserva;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class GestorReservas {

    // Se crea metodo para guardar la reserva en la base de datos
    public boolean registrarReserva(Reserva reserva) {
        String sql = "INSERT INTO reservas (Nombre, Fecha, Lugar, Duracion) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, reserva.getNombre());
            ps.setString(2, reserva.getFecha());
            ps.setString(3, reserva.getEspacio());
            ps.setInt(4, reserva.getDuracion());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }

    // Se crea metodo para traer la lista de reservas desde MySQL
    public List<Reserva> obtenerReservas() {
        List<Reserva> lista = new ArrayList<>();
        String sql = "SELECT * FROM reservas";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Reserva(
                    rs.getInt("ID"),
                    rs.getString("Nombre"),
                    rs.getString("Fecha"),
                    rs.getString("Lugar"),
                    rs.getInt("Duracion")
                ));
            }
        } catch (SQLException e) { }
        return lista;
    }

    // Se crea metodo para eliminar una reserva por su numero de ID
    public boolean eliminarReserva(int id) {
        String sql = "DELETE FROM reservas WHERE ID = ?";
        try (Connection con = Conexion.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            return false;
        }
    }
}
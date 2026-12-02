package com.utp.edu.reservas_hotel.dao;

import com.utp.edu.reservas_hotel.modelo.Habitacion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class HabitacionDAO {

    public List<Habitacion> listarDisponibles() {
        List<Habitacion> lista = new ArrayList<>();
        String sql = "SELECT id_habitacion, id_hotel, tipo_habitacion, es_privado, tamano_m2, precio_por_noche, estado "
                   + "FROM Habitacion WHERE estado = 'Disponible' ORDER BY id_habitacion ASC";

        try (Connection cn = ConexionDB.getConexion();
             PreparedStatement ps = cn != null ? cn.prepareStatement(sql) : null;
             ResultSet rs = ps != null ? ps.executeQuery() : null) {

            while (rs != null && rs.next()) {
                Habitacion hab = new Habitacion();
                hab.setIdHabitacion(rs.getInt("id_habitacion"));
                hab.setIdHotel(rs.getInt("id_hotel"));
                hab.setTipoHabitacion(rs.getString("tipo_habitacion"));
                hab.setEsPrivado(rs.getBoolean("es_privado"));
                hab.setTamanoM2(rs.getDouble("tamano_m2"));
                hab.setPrecioPorNoche(rs.getDouble("precio_por_noche"));
                hab.setEstado(rs.getString("estado"));
                lista.add(hab);
            }
        } catch (SQLException e) {
            System.out.println("Error al listar habitaciones -> " + e.getMessage());
        }
        return lista;
    }

    public Habitacion buscarPorId(int idHabitacion) {
        String sql = "SELECT id_habitacion, id_hotel, tipo_habitacion, es_privado, tamano_m2, precio_por_noche, estado "
                   + "FROM Habitacion WHERE id_habitacion = ?";

        try (Connection cn = ConexionDB.getConexion();
             PreparedStatement ps = cn != null ? cn.prepareStatement(sql) : null) {

            if (ps == null) {
                return null;
            }
            ps.setInt(1, idHabitacion);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Habitacion(
                        rs.getInt("id_habitacion"),
                        rs.getInt("id_hotel"),
                        rs.getString("tipo_habitacion"),
                        rs.getBoolean("es_privado"),
                        rs.getDouble("tamano_m2"),
                        rs.getDouble("precio_por_noche"),
                        rs.getString("estado")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar habitación -> " + e.getMessage());
        }
        return null;
    }
}
package com.utp.edu.reservas_hotel.dao;

import com.utp.edu.reservas_hotel.modelo.Huesped;
import com.utp.edu.reservas_hotel.modelo.Reserva;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ReservaDAO {

    public int registrarReservaCompleta(Huesped huesped, Reserva reserva) {
        String sqlBuscarHuesped = "SELECT id_huesped FROM Huesped WHERE documento_identidad = ?";
        String sqlActualizarHuesped = "UPDATE Huesped SET nombre_completo = ?, correo_electronico = ? WHERE id_huesped = ?";
        String sqlInsertarHuesped = "INSERT INTO Huesped (nombre_completo, documento_identidad, correo_electronico) VALUES (?, ?, ?)";
        String sqlInsertarReserva = "INSERT INTO Reserva (id_huesped, id_habitacion, fecha_checkin, fecha_checkout, total_dias, costo_total, estado_reserva) "
                                  + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        Connection cn = ConexionDB.getConexion();
        if (cn == null) {
            return -1;
        }

        try {
            cn.setAutoCommit(false);

            int idHuesped = -1;

            try (PreparedStatement psBuscar = cn.prepareStatement(sqlBuscarHuesped)) {
                psBuscar.setString(1, huesped.getDocumentoIdentidad());
                try (ResultSet rs = psBuscar.executeQuery()) {
                    if (rs.next()) {
                        idHuesped = rs.getInt("id_huesped");
                    }
                }
            }

            if (idHuesped > 0) {
                try (PreparedStatement psUpdate = cn.prepareStatement(sqlActualizarHuesped)) {
                    psUpdate.setString(1, huesped.getNombreCompleto());
                    psUpdate.setString(2, huesped.getCorreoElectronico());
                    psUpdate.setInt(3, idHuesped);
                    psUpdate.executeUpdate();
                }
            } else {
                try (PreparedStatement psInsertH = cn.prepareStatement(sqlInsertarHuesped, Statement.RETURN_GENERATED_KEYS)) {
                    psInsertH.setString(1, huesped.getNombreCompleto());
                    psInsertH.setString(2, huesped.getDocumentoIdentidad());
                    psInsertH.setString(3, huesped.getCorreoElectronico());
                    psInsertH.executeUpdate();

                    try (ResultSet keys = psInsertH.getGeneratedKeys()) {
                        if (keys.next()) {
                            idHuesped = keys.getInt(1);
                        }
                    }
                }
            }

            if (idHuesped <= 0) {
                cn.rollback();
                return -1;
            }

            int idReservaGenerada = -1;
            try (PreparedStatement psRes = cn.prepareStatement(sqlInsertarReserva, Statement.RETURN_GENERATED_KEYS)) {
                psRes.setInt(1, idHuesped);
                psRes.setInt(2, reserva.getIdHabitacion());
                psRes.setDate(3, Date.valueOf(reserva.getFechaCheckin()));
                psRes.setDate(4, Date.valueOf(reserva.getFechaCheckout()));
                psRes.setInt(5, reserva.getTotalDias());
                psRes.setDouble(6, reserva.getCostoTotal());
                psRes.setString(7, reserva.getEstadoReserva());
                psRes.executeUpdate();

                try (ResultSet keys = psRes.getGeneratedKeys()) {
                    if (keys.next()) {
                        idReservaGenerada = keys.getInt(1);
                    }
                }
            }

            if (idReservaGenerada <= 0) {
                cn.rollback();
                return -1;
            }

            cn.commit();
            huesped.setIdHuesped(idHuesped);
            reserva.setIdHuesped(idHuesped);
            reserva.setIdReserva(idReservaGenerada);
            return idReservaGenerada;

        } catch (SQLException e) {
            System.out.println("Error al registrar reserva (rollback aplicado) -> " + e.getMessage());
            try {
                cn.rollback();
            } catch (SQLException ex) {
                System.out.println("Error en rollback -> " + ex.getMessage());
            }
            return -1;
        } finally {
            try {
                cn.setAutoCommit(true);
                cn.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar conexión -> " + e.getMessage());
            }
        }
    }
}
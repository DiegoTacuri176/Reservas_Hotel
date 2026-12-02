package com.utp.edu.reservas_hotel.controlador;

import com.utp.edu.reservas_hotel.modelo.Habitacion;
import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.Window;
import java.time.LocalDate;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class FlujoReserva {

    private static Habitacion habitacionSeleccionada;
    private static LocalDate fechaCheckin;
    private static LocalDate fechaCheckout;
    private static int totalDias;
    private static double costoTotal;

    public static void setHabitacionSeleccionada(Habitacion hab) {
        habitacionSeleccionada = hab;
    }

    public static Habitacion getHabitacionSeleccionada() {
        return habitacionSeleccionada;
    }

    public static void setCotizacion(LocalDate checkin, LocalDate checkout, int dias, double total) {
        fechaCheckin = checkin;
        fechaCheckout = checkout;
        totalDias = dias;
        costoTotal = total;
    }

    public static LocalDate getFechaCheckin() {
        return fechaCheckin;
    }

    public static LocalDate getFechaCheckout() {
        return fechaCheckout;
    }

    public static int getTotalDias() {
        return totalDias;
    }

    public static double getCostoTotal() {
        return costoTotal;
    }

    public static void mostrarVista(JPanel vistaActual, JPanel nuevaVista) {
        nuevaVista.setPreferredSize(new Dimension(950, 650));

        Window ventana = SwingUtilities.getWindowAncestor(vistaActual);
        if (ventana instanceof JFrame frame) {
            JPanel panelContenedor = new JPanel(new BorderLayout());
            panelContenedor.add(nuevaVista, BorderLayout.CENTER);
            frame.setContentPane(panelContenedor);
            frame.revalidate();
            frame.repaint();
            return;
        }

        Container contenedor = vistaActual.getParent();
        if (contenedor != null) {
            contenedor.removeAll();
            contenedor.setLayout(new BorderLayout());
            contenedor.add(nuevaVista, BorderLayout.CENTER);
            contenedor.revalidate();
            contenedor.repaint();
        }
    }
}
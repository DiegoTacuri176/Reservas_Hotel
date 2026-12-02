package com.utp.edu.reservas_hotel;

import com.formdev.flatlaf.FlatLightLaf;
import com.utp.edu.reservas_hotel.vistas.FrmCatalogo;
import java.awt.BorderLayout;
import javax.swing.JFrame;
import javax.swing.UIManager;

public class Reservas_Hotel {

    public static void main(String[] args) {

        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception ex) {
            System.err.println("Fallo al inicializar FlatLaf");
        }

        java.awt.EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame("Hotel Boutique Cusco - Catálogo de Habitaciones");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(966, 689);
            frame.setLocationRelativeTo(null);
            frame.setLayout(new BorderLayout());

            frame.add(new FrmCatalogo(), BorderLayout.CENTER);

            frame.setVisible(true);
        });
    }
}
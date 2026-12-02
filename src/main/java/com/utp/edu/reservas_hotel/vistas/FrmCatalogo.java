package com.utp.edu.reservas_hotel.vistas;

import com.utp.edu.reservas_hotel.controlador.FlujoReserva;
import com.utp.edu.reservas_hotel.dao.HabitacionDAO;
import com.utp.edu.reservas_hotel.modelo.Habitacion;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import org.kordamp.ikonli.swing.FontIcon;
import org.kordamp.ikonli.materialdesign.MaterialDesign;

/*
- Autor: Tacuri
- Fecha: 5/10/26
- Version: 1
*/

public class FrmCatalogo extends javax.swing.JPanel {

    private List<Habitacion> habitaciones = new ArrayList<>();

    public FrmCatalogo() {
        initComponents();
        cargarHabitaciones();

        int anchoImg = 240;
        int altoImg = 140;

        colocarImagen(jLabel12, "hab1.png", anchoImg, altoImg);
        colocarImagen(jLabel13, "hab2.png", anchoImg, altoImg);
        colocarImagen(jLabel17, "hab3.png", anchoImg, altoImg);

        aplicarEstilos();
    }

    private void cargarHabitaciones() {
        HabitacionDAO dao = new HabitacionDAO();
        habitaciones = dao.listarDisponibles();

        if (habitaciones.isEmpty()) {
            habitaciones.add(new Habitacion(1, 1, "Hab. Simple Standard", true, 15.0, 180.00, "Disponible"));
            habitaciones.add(new Habitacion(2, 1, "Hab. Doble/Matrimon", true, 22.0, 260.00, "Disponible"));
            habitaciones.add(new Habitacion(3, 1, "Hab. Suite Executive", true, 35.0, 350.00, "Disponible"));
        }

        if (habitaciones.size() >= 1) {
            Habitacion h1 = habitaciones.get(0);
            jLabel9.setText(h1.getTipoHabitacion() + " (S/. " + String.format("%.2f", h1.getPrecioPorNoche()) + ")");
            jLabel11.setText("Tamaño: " + (int) h1.getTamanoM2() + " m2");
        }
        if (habitaciones.size() >= 2) {
            Habitacion h2 = habitaciones.get(1);
            jLabel14.setText(h2.getTipoHabitacion() + " (S/. " + String.format("%.2f", h2.getPrecioPorNoche()) + ")");
            jLabel16.setText("Tamaño: " + (int) h2.getTamanoM2() + " m2");
        }
        if (habitaciones.size() >= 3) {
            Habitacion h3 = habitaciones.get(2);
            jLabel18.setText(h3.getTipoHabitacion() + " (S/. " + String.format("%.2f", h3.getPrecioPorNoche()) + ")");
            jLabel20.setText("Tamaño: " + (int) h3.getTamanoM2() + " m2");
        }
    }

    private void seleccionarHabitacion(int indice) {
        if (habitaciones == null || habitaciones.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "No hay habitaciones cargadas.", "Aviso", javax.swing.JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (indice >= 0 && indice < habitaciones.size()) {
            FlujoReserva.setHabitacionSeleccionada(habitaciones.get(indice));
            FlujoReserva.mostrarVista(this, new FrmCotizacion());
        } else {
            javax.swing.JOptionPane.showMessageDialog(this, "Esta habitación no está disponible en la lista actual.", "Aviso", javax.swing.JOptionPane.INFORMATION_MESSAGE);
        }
    }

    private void aplicarEstilos() {
        this.setBackground(new Color(245, 247, 250));
        this.setLayout(null);

        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 26));
        jLabel1.setForeground(new Color(26, 36, 33));
        jLabel2.setFont(new Font("Segoe UI", Font.ITALIC, 14));
        jLabel2.setForeground(new Color(100, 100, 100));
        jLabel3.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        jLabel4.setFont(new Font("Segoe UI", Font.BOLD, 18));

        try {
            Color colorIcono = new Color(197, 160, 89);
            jLabel5.setIcon(FontIcon.of(MaterialDesign.MDI_POOL, 24, colorIcono));
            jLabel6.setIcon(FontIcon.of(MaterialDesign.MDI_GLASS_MUG, 24, colorIcono));
            jLabel7.setIcon(FontIcon.of(MaterialDesign.MDI_WIFI, 24, colorIcono));
            jLabel8.setIcon(FontIcon.of(MaterialDesign.MDI_CAR, 24, colorIcono));
        } catch (Exception e) {
        }

        Font fontTitulos = new Font("Segoe UI", Font.BOLD, 15);
        jLabel9.setFont(fontTitulos);
        jLabel14.setFont(fontTitulos);
        jLabel18.setFont(fontTitulos);

        Font fontDesc = new Font("Segoe UI", Font.PLAIN, 13);
        javax.swing.JLabel[] descripciones = {jLabel10, jLabel11, jLabel15, jLabel16, jLabel19, jLabel20};
        for (javax.swing.JLabel desc : descripciones) {
            desc.setFont(fontDesc);
            desc.setForeground(new Color(80, 80, 80));
        }

        javax.swing.JButton[] botones = {jButton1, jButton2, jButton3};
        for (javax.swing.JButton btn : botones) {
            btn.setBackground(new Color(197, 160, 89));
            btn.setForeground(Color.WHITE);
            btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btn.setFocusPainted(false);
            btn.setBorder(BorderFactory.createEmptyBorder());
        }

        jLabel1.setBounds(50, 30, 400, 40);
        jLabel2.setBounds(390, 40, 250, 30);
        jLabel3.setBounds(50, 70, 400, 30);
        jLabel4.setBounds(50, 120, 150, 30);

        jLabel5.setBounds(50, 160, 160, 30);
        jLabel6.setBounds(230, 160, 180, 30);
        jLabel7.setBounds(430, 160, 100, 30);
        jLabel8.setBounds(540, 160, 180, 30);

        int cardY = 220;
        int cardW = 260;
        int cardH = 370;

        jPanel1.setBounds(50, cardY, cardW, cardH);
        jPanel3.setBounds(335, cardY, cardW, cardH);
        jPanel5.setBounds(620, cardY, cardW, cardH);

        javax.swing.JPanel[] tarjetas = {jPanel1, jPanel3, jPanel5};
        for (javax.swing.JPanel tarjeta : tarjetas) {
            tarjeta.setLayout(null);
            tarjeta.setBackground(Color.WHITE);
            tarjeta.setBorder(BorderFactory.createLineBorder(new Color(230, 230, 230), 1));
        }

        javax.swing.JPanel[] panelesImg = {jPanel2, jPanel4, jPanel6};
        for (javax.swing.JPanel pImg : panelesImg) {
            pImg.setLayout(null);
            pImg.setBounds(10, 10, 240, 140);
            pImg.setBackground(Color.WHITE);
            pImg.setBorder(null);
        }

        jLabel12.setBounds(0, 0, 240, 140);
        jLabel9.setBounds(20, 170, 220, 25);
        jLabel10.setBounds(20, 210, 220, 20);
        jLabel11.setBounds(20, 240, 220, 20);
        jButton2.setBounds(30, 300, 200, 40);

        jLabel13.setBounds(0, 0, 240, 140);
        jLabel14.setBounds(20, 170, 220, 25);
        jLabel15.setBounds(20, 210, 220, 20);
        jLabel16.setBounds(20, 240, 220, 20);
        jButton1.setBounds(30, 300, 200, 40);

        jLabel17.setBounds(0, 0, 240, 140);
        jLabel18.setBounds(20, 170, 220, 25);
        jLabel19.setBounds(20, 210, 220, 20);
        jLabel20.setBounds(20, 240, 220, 20);
        jButton3.setBounds(30, 300, 200, 40);

        this.revalidate();
        this.repaint();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel12 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel13 = new javax.swing.JLabel();
        jLabel14 = new javax.swing.JLabel();
        jLabel15 = new javax.swing.JLabel();
        jLabel16 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel5 = new javax.swing.JPanel();
        jPanel6 = new javax.swing.JPanel();
        jLabel17 = new javax.swing.JLabel();
        jLabel18 = new javax.swing.JLabel();
        jLabel19 = new javax.swing.JLabel();
        jLabel20 = new javax.swing.JLabel();
        jButton3 = new javax.swing.JButton();

        jLabel1.setText("HOTEL BOUTIQUE CUSCO");

        jLabel2.setText("Hotel boutique / privado");

        jLabel3.setText("Av. El Sol 456, Centro Histórico, Cusco, Perú");

        jLabel4.setText("Servicios");

        jLabel5.setText("Piscina temperada");

        jLabel6.setText("Bar & Resto-Lounge");

        jLabel7.setText("Wi-Fi");

        jLabel8.setText("Estacionamiento");

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel9.setText("Hab. Simple Standard");

        jLabel10.setText("Capacidad: 1 pers.");

        jLabel11.setText("Tamaño: 15 m2");

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel12.setText("IMAGEN AQUI");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(83, 83, 83)
                .addComponent(jLabel12)
                .addContainerGap(93, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel12)
                .addContainerGap(46, Short.MAX_VALUE))
        );

        jButton2.setText("SELECCIONAR");
        jButton2.addActionListener(this::jButton2ActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11)
                            .addComponent(jLabel10)
                            .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(99, 99, 99)
                        .addComponent(jButton2)))
                .addContainerGap(21, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel10)
                .addGap(18, 18, 18)
                .addComponent(jLabel11)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 42, Short.MAX_VALUE)
                .addComponent(jButton2)
                .addGap(22, 22, 22))
        );

        jPanel3.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jPanel4.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel13.setText("IMAGEN AQUI");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(83, 83, 83)
                .addComponent(jLabel13)
                .addContainerGap(79, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel13)
                .addContainerGap(32, Short.MAX_VALUE))
        );

        jLabel14.setText("Hab. Doble/Matrimon");

        jLabel15.setText("Capacidad: 2 pers.");

        jLabel16.setText("Tamaño: 22 m2");

        jButton1.setText("SELECCIONAR");
        jButton1.addActionListener(this::jButton1ActionPerformed);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel16)
                    .addComponent(jLabel15)
                    .addComponent(jLabel14)
                    .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(38, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(99, 99, 99))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jPanel4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43)
                .addComponent(jLabel14)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel15)
                .addGap(18, 18, 18)
                .addComponent(jLabel16)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(26, 26, 26))
        );

        jPanel5.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jPanel6.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        jLabel17.setText("IMAGEN AQUI");

        javax.swing.GroupLayout jPanel6Layout = new javax.swing.GroupLayout(jPanel6);
        jPanel6.setLayout(jPanel6Layout);
        jPanel6Layout.setHorizontalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(83, 83, 83)
                .addComponent(jLabel17)
                .addContainerGap(79, Short.MAX_VALUE))
        );
        jPanel6Layout.setVerticalGroup(
            jPanel6Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel6Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addComponent(jLabel17)
                .addContainerGap(32, Short.MAX_VALUE))
        );

        jLabel18.setText("Hab. Suite Executive");

        jLabel19.setText("Capacidad: 2-3 pers.");

        jLabel20.setText("Tamaño: 35 m2");

        jButton3.setText("SELECCIONAR");
        jButton3.addActionListener(this::jButton3ActionPerformed);

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel20)
                    .addComponent(jLabel19)
                    .addComponent(jLabel18)
                    .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(31, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton3)
                .addGap(99, 99, 99))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(26, 26, 26)
                .addComponent(jPanel6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43)
                .addComponent(jLabel18)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel19)
                .addGap(18, 18, 18)
                .addComponent(jLabel20)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jButton3)
                .addGap(26, 26, 26))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(35, 35, 35)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(16, 16, 16)
                                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(6, 6, 6)
                                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 197, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(45, 45, 45)
                                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(45, 45, 45)
                                .addComponent(jPanel5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addGap(376, 376, 376)
                                .addComponent(jLabel7))))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(190, 190, 190)
                        .addComponent(jLabel5)
                        .addGap(203, 203, 203)
                        .addComponent(jLabel6)
                        .addGap(300, 300, 300)
                        .addComponent(jLabel8))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 472, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 517, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(38, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 46, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 22, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel6)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addGap(38, 38, 38)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(50, 50, 50))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        seleccionarHabitacion(1);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        seleccionarHabitacion(2);
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        seleccionarHabitacion(3);
    }//GEN-LAST:event_jButton3ActionPerformed

    
    private void colocarImagen(javax.swing.JLabel label, String nombreArchivo, int ancho, int alto) {
        try {
            String ruta = "/com/utp/edu/reservas_hotel/imagenes/" + nombreArchivo;
            java.net.URL url = getClass().getResource(ruta);
            if (url == null) {
                url = getClass().getClassLoader().getResource("com/utp/edu/reservas_hotel/imagenes/" + nombreArchivo);
            }
            if (url != null) {
                javax.swing.ImageIcon iconoOriginal = new javax.swing.ImageIcon(url);
                java.awt.Image imagenEscalada = iconoOriginal.getImage().getScaledInstance(ancho, alto, java.awt.Image.SCALE_SMOOTH);
                label.setIcon(new javax.swing.ImageIcon(imagenEscalada));
                label.setText("");
            }
        } catch (Exception e) {}
    }
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
    private javax.swing.JLabel jLabel18;
    private javax.swing.JLabel jLabel19;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel20;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    // End of variables declaration//GEN-END:variables
}
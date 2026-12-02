package com.utp.edu.reservas_hotel.vistas;

import com.toedter.calendar.JDateChooser;
import com.utp.edu.reservas_hotel.controlador.FlujoReserva;
import com.utp.edu.reservas_hotel.modelo.Habitacion;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

/*
- Autor: Tacuri
- Fecha: 8/10/26
- Version: 1
*/

public class FrmCotizacion extends javax.swing.JPanel {

    private JDateChooser dateChooserIn;
    private JDateChooser dateChooserOut;
    private double tarifaPorNoche = 350.00;
    private int totalNochesCalculadas = 0;
    private double costoTotalCalculado = 0.0;

    public FrmCotizacion() {
        initComponents();
        aplicarEstilos();
        cargarHabitacionSeleccionada();
        configurarEventos();
    }

    private void cargarHabitacionSeleccionada() {
        Habitacion hab = FlujoReserva.getHabitacionSeleccionada();
        if (hab != null) {
            tarifaPorNoche = hab.getPrecioPorNoche();
            jLabel9.setText(hab.getTipoHabitacion() + " (S/. " + String.format("%.2f", tarifaPorNoche) + ")");
        }
    }

    private void configurarEventos() {
        dateChooserIn.getDateEditor().addPropertyChangeListener("date", evt -> calcularEstancia());
        dateChooserOut.getDateEditor().addPropertyChangeListener("date", evt -> calcularEstancia());

        jToggleButton1.addActionListener(e -> {
            calcularEstancia();
            Date dIn = dateChooserIn.getDate();
            Date dOut = dateChooserOut.getDate();

            if (dIn == null || dOut == null) {
                JOptionPane.showMessageDialog(this, "Selecciona las fechas de Check-In y Check-Out.", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (totalNochesCalculadas <= 0) {
                JOptionPane.showMessageDialog(this, "La fecha de Check-Out debe ser posterior a la de Check-In.", "Fechas inválidas", JOptionPane.WARNING_MESSAGE);
                return;
            }

            LocalDate inicio = dIn.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            LocalDate fin = dOut.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
            FlujoReserva.setCotizacion(inicio, fin, totalNochesCalculadas, costoTotalCalculado);
            FlujoReserva.mostrarVista(this, new FrmRegistro());
        });
    }

    private void calcularEstancia() {
        Date dIn = dateChooserIn.getDate();
        Date dOut = dateChooserOut.getDate();

        if (dIn == null || dOut == null) {
            totalNochesCalculadas = 0;
            costoTotalCalculado = 0.0;
            jLabel8.setText("--");
            jLabel11.setText("S/. 0.00");
            return;
        }

        LocalDate inicio = dIn.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        LocalDate fin = dOut.toInstant().atZone(ZoneId.systemDefault()).toLocalDate();
        long dias = ChronoUnit.DAYS.between(inicio, fin);

        if (dias <= 0) {
            totalNochesCalculadas = 0;
            costoTotalCalculado = 0.0;
            jLabel8.setText("0");
            jLabel11.setText("S/. 0.00");
            return;
        }

        totalNochesCalculadas = (int) dias;
        costoTotalCalculado = totalNochesCalculadas * tarifaPorNoche;
        jLabel8.setText(String.valueOf(totalNochesCalculadas));
        jLabel11.setText("S/. " + String.format("%.2f", costoTotalCalculado));
    }

    private void aplicarEstilos() {
        this.setBackground(new Color(245, 247, 250));
        this.setLayout(null);

        jLabel1.setText("Cotización de Estancia");
        jLabel1.setFont(new Font("Segoe UI", Font.BOLD, 26));
        jLabel1.setForeground(new Color(26, 36, 33));
        jLabel1.setHorizontalAlignment(SwingConstants.CENTER);
        jLabel1.setBounds(0, 40, 950, 40);

        int cardW = 420;
        int cardH = 360;
        jPanel1.setBounds(40, 120, cardW, cardH);
        jPanel2.setBounds(490, 120, cardW, cardH);

        javax.swing.JPanel[] tarjetas = {jPanel1, jPanel2};
        for (javax.swing.JPanel tarjeta : tarjetas) {
            tarjeta.setLayout(null);
            tarjeta.setBackground(Color.WHITE);
            tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            ));
        }

        jLabel3.setText("Fechas de Reserva");
        jLabel3.setFont(new Font("Segoe UI", Font.BOLD, 18));
        jLabel3.setForeground(new Color(197, 160, 89));
        jLabel3.setBounds(30, 25, 360, 30);

        jLabel4.setText("Check-In");
        jLabel4.setFont(new Font("Segoe UI", Font.BOLD, 14));
        jLabel4.setBounds(30, 80, 360, 20);

        dateChooserIn = new JDateChooser();
        dateChooserIn.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panelFechaIn.setLayout(new BorderLayout());
        panelFechaIn.add(dateChooserIn, BorderLayout.CENTER);
        panelFechaIn.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panelFechaIn.setBackground(Color.WHITE);
        panelFechaIn.setBounds(30, 105, 360, 40);

        jLabel5.setText("Check-Out");
        jLabel5.setFont(new Font("Segoe UI", Font.BOLD, 14));
        jLabel5.setBounds(30, 175, 360, 20);

        dateChooserOut = new JDateChooser();
        dateChooserOut.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        panelFechaOut.setLayout(new BorderLayout());
        panelFechaOut.add(dateChooserOut, BorderLayout.CENTER);
        panelFechaOut.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        panelFechaOut.setBackground(Color.WHITE);
        panelFechaOut.setBounds(30, 200, 360, 40);

        jPanel1.add(jLabel3);
        jPanel1.add(jLabel4);
        jPanel1.add(panelFechaIn);
        jPanel1.add(jLabel5);
        jPanel1.add(panelFechaOut);

        jLabel2.setText("Cálculos y Resumen");
        jLabel2.setFont(new Font("Segoe UI", Font.BOLD, 18));
        jLabel2.setForeground(new Color(197, 160, 89));
        jLabel2.setBounds(30, 25, 360, 30);

        jLabel6.setText("Habitación Elegida:");
        jLabel6.setFont(new Font("Segoe UI", Font.BOLD, 14));
        jLabel6.setBounds(30, 80, 360, 20);

        jLabel9.setText("Suite Executive (S/. 350.00)");
        jLabel9.setFont(new Font("Segoe UI", Font.BOLD, 16));
        jLabel9.setForeground(new Color(197, 160, 89));
        jLabel9.setBounds(30, 105, 360, 30);

        jLabel7.setText("Total Noches:");
        jLabel7.setFont(new Font("Segoe UI", Font.BOLD, 14));
        jLabel7.setBounds(30, 160, 150, 30);

        jLabel8.setText("--");
        jLabel8.setFont(new Font("Segoe UI", Font.BOLD, 16));
        jLabel8.setBounds(180, 160, 200, 30);

        jSeparator1.setBounds(30, 220, 360, 10);

        jLabel10.setText("Costo Total:");
        jLabel10.setFont(new Font("Segoe UI", Font.BOLD, 18));
        jLabel10.setBounds(30, 250, 150, 40);

        jLabel11.setText("S/. 0.00");
        jLabel11.setFont(new Font("Segoe UI", Font.BOLD, 22));
        jLabel11.setForeground(new Color(26, 36, 33));
        jLabel11.setHorizontalAlignment(SwingConstants.RIGHT);
        jLabel11.setBounds(180, 250, 210, 40);

        jPanel2.add(jLabel2);
        jPanel2.add(jLabel6);
        jPanel2.add(jLabel9);
        jPanel2.add(jLabel7);
        jPanel2.add(jLabel8);
        jPanel2.add(jSeparator1);
        jPanel2.add(jLabel10);
        jPanel2.add(jLabel11);

        jToggleButton1.setText("Calcular y Continuar");
        jToggleButton1.setBackground(new Color(26, 36, 33));
        jToggleButton1.setForeground(Color.WHITE);
        jToggleButton1.setFont(new Font("Segoe UI", Font.BOLD, 16));
        jToggleButton1.setCursor(new Cursor(Cursor.HAND_CURSOR));
        jToggleButton1.setFocusPainted(false);
        jToggleButton1.setBorder(BorderFactory.createEmptyBorder());
        jToggleButton1.setBounds(335, 520, 280, 50);

        this.add(jLabel1);
        this.add(jPanel1);
        this.add(jPanel2);
        this.add(jToggleButton1);

        this.revalidate();
        this.repaint();
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        panelFechaIn = new javax.swing.JPanel();
        panelFechaOut = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jToggleButton1 = new javax.swing.JToggleButton();

        jLabel1.setText("Cotazacion de Instancia");

        jPanel1.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel3.setText("Fechas");

        jLabel4.setText("Check-In");

        jLabel5.setText("Check-Out");

        panelFechaIn.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        javax.swing.GroupLayout panelFechaInLayout = new javax.swing.GroupLayout(panelFechaIn);
        panelFechaIn.setLayout(panelFechaInLayout);
        panelFechaInLayout.setHorizontalGroup(
            panelFechaInLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );
        panelFechaInLayout.setVerticalGroup(
            panelFechaInLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 79, Short.MAX_VALUE)
        );

        panelFechaOut.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        javax.swing.GroupLayout panelFechaOutLayout = new javax.swing.GroupLayout(panelFechaOut);
        panelFechaOut.setLayout(panelFechaOutLayout);
        panelFechaOutLayout.setHorizontalGroup(
            panelFechaOutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 291, Short.MAX_VALUE)
        );
        panelFechaOutLayout.setVerticalGroup(
            panelFechaOutLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 76, Short.MAX_VALUE)
        );

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(46, 46, 46)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelFechaOut, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jLabel5)
                    .addComponent(jLabel4)
                    .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelFechaIn, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(121, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelFechaIn, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel5)
                .addGap(18, 18, 18)
                .addComponent(panelFechaOut, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(32, Short.MAX_VALUE))
        );

        jPanel2.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        jLabel2.setText("Calculos");

        jLabel6.setText("Habitacion Elegida:");

        jLabel7.setText("Total Noches :");

        jLabel8.setText("jLabel8");

        jLabel9.setText("jLabel9");

        jLabel10.setText("Costo Total :");

        jLabel11.setText("jLabel11");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(47, 47, 47)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel9)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addComponent(jLabel7)
                                .addGap(67, 67, 67)
                                .addComponent(jLabel8))
                            .addComponent(jLabel6)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(55, 55, 55)
                        .addComponent(jLabel10)
                        .addGap(55, 55, 55)
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 205, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(56, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 27, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jLabel6)
                .addGap(26, 26, 26)
                .addComponent(jLabel9)
                .addGap(46, 46, 46)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(jLabel8))
                .addGap(30, 30, 30)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(42, 42, 42)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(jLabel11))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        jToggleButton1.setText("Continuar al Registro");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(59, 59, 59)
                        .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(82, 82, 82)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(348, 348, 348)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 383, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(51, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(jToggleButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 299, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(397, 397, 397))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addComponent(jToggleButton1, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(32, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JPanel panelFechaIn;
    private javax.swing.JPanel panelFechaOut;
    // End of variables declaration//GEN-END:variables
}

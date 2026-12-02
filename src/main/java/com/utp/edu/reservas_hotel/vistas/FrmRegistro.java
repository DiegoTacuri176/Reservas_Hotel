package com.utp.edu.reservas_hotel.vistas;

import com.utp.edu.reservas_hotel.controlador.FlujoReserva;
import com.utp.edu.reservas_hotel.dao.ReservaDAO;
import com.utp.edu.reservas_hotel.modelo.Habitacion;
import com.utp.edu.reservas_hotel.modelo.Huesped;
import com.utp.edu.reservas_hotel.modelo.Reserva;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.time.LocalDate;
import javax.swing.BorderFactory;
import javax.swing.JOptionPane;
import javax.swing.SwingConstants;

/* 
- Autor: Tacuri
- Fecha: 12/10/26
- Version: 1 
*/

public class FrmRegistro extends javax.swing.JPanel {

    public FrmRegistro() {
        initComponents();
        AplicarEstilo();
        cargarResumen();
        configurarEventos();
    }

    private void cargarResumen() {
        Habitacion hab = FlujoReserva.getHabitacionSeleccionada();
        LocalDate in = FlujoReserva.getFechaCheckin();
        LocalDate out = FlujoReserva.getFechaCheckout();
        int noches = FlujoReserva.getTotalDias();
        double total = FlujoReserva.getCostoTotal();

        if (hab != null) {
            lblResHabitacion.setText("Habitación: " + hab.getTipoHabitacion());
        }
        if (in != null && out != null) {
            lblResFechas.setText("Fechas: " + in + " - " + out);
        }
        if (noches > 0) {
            lblResNoches.setText("Duración: " + noches + " Noches");
            lblResTotal.setText("Total a Pagar: S/. " + String.format("%.2f", total));
        }
    }

    private void configurarEventos() {
        btnConfirmar.addActionListener(e -> confirmarReserva());
    }

    private void confirmarReserva() {
        String nombre = txtNombre.getText().trim();
        String documento = txtDocumento.getText().trim();
        String correo = txtCorreo.getText().trim();

        if (nombre.isEmpty() || documento.isEmpty() || correo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Completa nombres, documento y correo electrónico.", "Campos obligatorios", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Habitacion hab = FlujoReserva.getHabitacionSeleccionada();
        LocalDate in = FlujoReserva.getFechaCheckin();
        LocalDate out = FlujoReserva.getFechaCheckout();
        int noches = FlujoReserva.getTotalDias();
        double total = FlujoReserva.getCostoTotal();

        if (hab == null || in == null || out == null || noches <= 0) {
            JOptionPane.showMessageDialog(this, "Faltan datos de habitación o fechas de cotización.", "Error de flujo", JOptionPane.ERROR_MESSAGE);
            return;
        }

        Huesped huesped = new Huesped(nombre, documento, correo);
        Reserva reserva = new Reserva(0, 0, hab.getIdHabitacion(), in, out, noches, total, "Confirmada");

        ReservaDAO dao = new ReservaDAO();
        int idReserva = dao.registrarReservaCompleta(huesped, reserva);

        if (idReserva > 0) {
            JOptionPane.showMessageDialog(
                this,
                "Reserva #" + idReserva + " confirmada y guardada en la base de datos.",
                "Éxito",
                JOptionPane.INFORMATION_MESSAGE
            );
            FlujoReserva.setCotizacion(null, null, 0, 0.0);
            FlujoReserva.mostrarVista(this, new FrmCatalogo());
        } else {
            JOptionPane.showMessageDialog(
                this,
                "No se pudo registrar la reserva. Verifica la conexión con MySQL y los datos de la habitación.",
                "Error al guardar",
                JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void AplicarEstilo() {
        this.setBackground(new Color(245, 247, 250));
        this.setLayout(null);

        lblTitulo.setText("Registro de Huésped y Confirmación");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblTitulo.setForeground(new Color(26, 36, 33));
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER);
        lblTitulo.setBounds(0, 40, 950, 40);

        int cardW = 420;
        int cardH = 360;
        panelFormulario.setBounds(40, 120, cardW, cardH);
        panelResumen.setBounds(490, 120, cardW, cardH);

        javax.swing.JPanel[] tarjetas = {panelFormulario, panelResumen};
        for (javax.swing.JPanel tarjeta : tarjetas) {
            tarjeta.setLayout(null);
            tarjeta.setBackground(Color.WHITE);
            tarjeta.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(230, 230, 230), 1),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
            ));
        }

        lblTituloForm.setText("Datos del Cliente");
        lblTituloForm.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTituloForm.setForeground(new Color(197, 160, 89));
        lblTituloForm.setBounds(30, 25, 360, 30);

        lblNombre.setText("Nombres y Apellidos Completos:");
        lblNombre.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblNombre.setBounds(30, 75, 360, 20);

        txtNombre.setText("");
        txtNombre.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtNombre.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        txtNombre.setBounds(30, 100, 360, 35);

        lblDocumento.setText("Documento de Identidad (DNI/Pasaporte):");
        lblDocumento.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblDocumento.setBounds(30, 155, 360, 20);

        txtDocumento.setText("");
        txtDocumento.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtDocumento.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        txtDocumento.setBounds(30, 180, 360, 35);

        lblCorreo.setText("Correo Electrónico:");
        lblCorreo.setFont(new Font("Segoe UI", Font.BOLD, 13));
        lblCorreo.setBounds(30, 235, 360, 20);

        txtCorreo.setText("");
        txtCorreo.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        txtCorreo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200)),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        txtCorreo.setBounds(30, 260, 360, 35);

        panelFormulario.add(lblTituloForm);
        panelFormulario.add(lblNombre);
        panelFormulario.add(txtNombre);
        panelFormulario.add(lblDocumento);
        panelFormulario.add(txtDocumento);
        panelFormulario.add(lblCorreo);
        panelFormulario.add(txtCorreo);

        lblTituloResumen.setText("Detalle de la Operación");
        lblTituloResumen.setFont(new Font("Segoe UI", Font.BOLD, 18));
        lblTituloResumen.setForeground(new Color(197, 160, 89));
        lblTituloResumen.setBounds(30, 25, 360, 30);

        Font fontResumen = new Font("Segoe UI", Font.PLAIN, 15);
        lblResHabitacion.setText("Habitación: Suite Executive");
        lblResHabitacion.setFont(fontResumen);
        lblResHabitacion.setBounds(30, 80, 360, 30);

        lblResFechas.setText("Fechas: 14 Oct 2026 - 29 Oct 2026");
        lblResFechas.setFont(fontResumen);
        lblResFechas.setBounds(30, 130, 360, 30);

        lblResNoches.setText("Duración: 15 Noches");
        lblResNoches.setFont(fontResumen);
        lblResNoches.setBounds(30, 180, 360, 30);

        jSeparator1.setBounds(30, 240, 360, 10);

        lblResTotal.setText("Total a Pagar: S/. 5250.00");
        lblResTotal.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblResTotal.setForeground(new Color(26, 36, 33));
        lblResTotal.setBounds(30, 270, 360, 40);

        panelResumen.add(lblTituloResumen);
        panelResumen.add(lblResHabitacion);
        panelResumen.add(lblResFechas);
        panelResumen.add(lblResNoches);
        panelResumen.add(jSeparator1);
        panelResumen.add(lblResTotal);

        btnConfirmar.setText("Confirmar Reserva");
        btnConfirmar.setBackground(new Color(26, 36, 33));
        btnConfirmar.setForeground(Color.WHITE);
        btnConfirmar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnConfirmar.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnConfirmar.setFocusPainted(false);
        btnConfirmar.setBorder(BorderFactory.createEmptyBorder());
        btnConfirmar.setBounds(335, 520, 280, 50);

        this.add(lblTitulo);
        this.add(panelFormulario);
        this.add(panelResumen);
        this.add(btnConfirmar);

        this.revalidate();
        this.repaint();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        panelFormulario = new javax.swing.JPanel();
        lblNombre = new javax.swing.JLabel();
        lblTituloForm = new javax.swing.JLabel();
        lblDocumento = new javax.swing.JLabel();
        lblCorreo = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtDocumento = new javax.swing.JTextField();
        txtCorreo = new javax.swing.JTextField();
        panelResumen = new javax.swing.JPanel();
        lblTituloResumen = new javax.swing.JLabel();
        lblResHabitacion = new javax.swing.JLabel();
        lblResFechas = new javax.swing.JLabel();
        lblResNoches = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        lblResTotal = new javax.swing.JLabel();
        btnConfirmar = new javax.swing.JButton();

        lblTitulo.setText("lblTitulo");

        panelFormulario.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        lblNombre.setText("lblNombre");

        lblTituloForm.setText("lblTituloForm");

        lblDocumento.setText("lblDocumento");

        lblCorreo.setText("lblCorreo");

        txtNombre.setText("txtNombre");

        txtDocumento.setText("txtDocumento");

        txtCorreo.setText("txtCorreo");

        javax.swing.GroupLayout panelFormularioLayout = new javax.swing.GroupLayout(panelFormulario);
        panelFormulario.setLayout(panelFormularioLayout);
        panelFormularioLayout.setHorizontalGroup(
            panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormularioLayout.createSequentialGroup()
                .addGroup(panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelFormularioLayout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addGroup(panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNombre)
                            .addComponent(lblDocumento)
                            .addComponent(lblCorreo)
                            .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(panelFormularioLayout.createSequentialGroup()
                        .addGap(126, 126, 126)
                        .addComponent(lblTituloForm)))
                .addContainerGap(234, Short.MAX_VALUE))
        );
        panelFormularioLayout.setVerticalGroup(
            panelFormularioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelFormularioLayout.createSequentialGroup()
                .addGap(37, 37, 37)
                .addComponent(lblTituloForm)
                .addGap(41, 41, 41)
                .addComponent(lblNombre)
                .addGap(18, 18, 18)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(39, 39, 39)
                .addComponent(lblDocumento)
                .addGap(26, 26, 26)
                .addComponent(txtDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(63, 63, 63)
                .addComponent(lblCorreo)
                .addGap(40, 40, 40)
                .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(123, Short.MAX_VALUE))
        );

        panelResumen.setBorder(javax.swing.BorderFactory.createEtchedBorder());

        lblTituloResumen.setText("lblTituloResumen");

        lblResHabitacion.setText("lblResHabitacion");

        lblResFechas.setText("lblResFechas");

        lblResNoches.setText("lblResNoches");

        lblResTotal.setText("lblResTotal");

        javax.swing.GroupLayout panelResumenLayout = new javax.swing.GroupLayout(panelResumen);
        panelResumen.setLayout(panelResumenLayout);
        panelResumenLayout.setHorizontalGroup(
            panelResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1)
            .addGroup(panelResumenLayout.createSequentialGroup()
                .addGroup(panelResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelResumenLayout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addGroup(panelResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblResNoches)
                            .addComponent(lblResFechas)
                            .addComponent(lblResHabitacion)
                            .addComponent(lblTituloResumen)))
                    .addGroup(panelResumenLayout.createSequentialGroup()
                        .addGap(97, 97, 97)
                        .addComponent(lblResTotal)))
                .addContainerGap(267, Short.MAX_VALUE))
        );
        panelResumenLayout.setVerticalGroup(
            panelResumenLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelResumenLayout.createSequentialGroup()
                .addGap(61, 61, 61)
                .addComponent(lblTituloResumen)
                .addGap(18, 18, 18)
                .addComponent(lblResHabitacion)
                .addGap(35, 35, 35)
                .addComponent(lblResFechas)
                .addGap(18, 18, 18)
                .addComponent(lblResNoches)
                .addGap(59, 59, 59)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(lblResTotal)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        btnConfirmar.setText("btnConfirmar");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(61, 61, 61)
                        .addComponent(panelFormulario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(67, 67, 67)
                        .addComponent(panelResumen, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(381, 381, 381)
                        .addComponent(btnConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(347, 347, 347)
                        .addComponent(lblTitulo)))
                .addContainerGap(87, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(45, 45, 45)
                .addComponent(lblTitulo)
                .addGap(51, 51, 51)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelResumen, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelFormulario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addComponent(btnConfirmar, javax.swing.GroupLayout.PREFERRED_SIZE, 61, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29))
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnConfirmar;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JLabel lblCorreo;
    private javax.swing.JLabel lblDocumento;
    private javax.swing.JLabel lblNombre;
    private javax.swing.JLabel lblResFechas;
    private javax.swing.JLabel lblResHabitacion;
    private javax.swing.JLabel lblResNoches;
    private javax.swing.JLabel lblResTotal;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTituloForm;
    private javax.swing.JLabel lblTituloResumen;
    private javax.swing.JPanel panelFormulario;
    private javax.swing.JPanel panelResumen;
    private javax.swing.JTextField txtCorreo;
    private javax.swing.JTextField txtDocumento;
    private javax.swing.JTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}

package com.utp.edu.reservas_hotel.modelo;

public class Habitacion {

    private int idHabitacion;
    private int idHotel;
    private String tipoHabitacion;
    private boolean esPrivado;
    private double tamanoM2;
    private double precioPorNoche;
    private String estado;

    public Habitacion() {
    }

    public Habitacion(int idHabitacion, int idHotel, String tipoHabitacion, boolean esPrivado,
                      double tamanoM2, double precioPorNoche, String estado) {
        this.idHabitacion = idHabitacion;
        this.idHotel = idHotel;
        this.tipoHabitacion = tipoHabitacion;
        this.esPrivado = esPrivado;
        this.tamanoM2 = tamanoM2;
        this.precioPorNoche = precioPorNoche;
        this.estado = estado;
    }

    public int getIdHabitacion() {
        return idHabitacion;
    }

    public void setIdHabitacion(int idHabitacion) {
        this.idHabitacion = idHabitacion;
    }

    public int getIdHotel() {
        return idHotel;
    }

    public void setIdHotel(int idHotel) {
        this.idHotel = idHotel;
    }

    public String getTipoHabitacion() {
        return tipoHabitacion;
    }

    public void setTipoHabitacion(String tipoHabitacion) {
        this.tipoHabitacion = tipoHabitacion;
    }

    public boolean isEsPrivado() {
        return esPrivado;
    }

    public void setEsPrivado(boolean esPrivado) {
        this.esPrivado = esPrivado;
    }

    public double getTamanoM2() {
        return tamanoM2;
    }

    public void setTamanoM2(double tamanoM2) {
        this.tamanoM2 = tamanoM2;
    }

    public double getPrecioPorNoche() {
        return precioPorNoche;
    }

    public void setPrecioPorNoche(double precioPorNoche) {
        this.precioPorNoche = precioPorNoche;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
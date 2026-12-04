/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.reloj;

/**
 *
 * @author MrDeivid367
 */

import java.awt.Font;
import java.awt.event.ActionEvent;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.Timer;

public class RelojDigital extends JLabel {

    private boolean formato24Horas = true;
    private boolean alarmaActiva = false;
    private int horaAlarma = 8;
    private int minutoAlarma = 0;
    private String mensajeAlarma = "¡Alarma!";

    private final Timer timer;
    private final List<AlarmaListener> listeners = new ArrayList<>();
    private String ultimoMinutoDisparado = "";

    public RelojDigital() {
        setHorizontalAlignment(SwingConstants.CENTER);
        setFont(new Font("Monospaced", Font.BOLD, 28));
        actualizarTextoHora();

        timer = new Timer(1000, (ActionEvent e) -> tick());
        timer.start();
    }

    private void tick() {
        LocalTime ahora = LocalTime.now();
        actualizarTextoHora(ahora);

        if (alarmaActiva && ahora.getHour() == horaAlarma && ahora.getMinute() == minutoAlarma) {
            String claveMinuto = String.format("%02d:%02d", ahora.getHour(), ahora.getMinute());
            if (!claveMinuto.equals(ultimoMinutoDisparado)) {
                ultimoMinutoDisparado = claveMinuto;
                dispararAlarma(new AlarmaEvent(this, mensajeAlarma, horaAlarma, minutoAlarma));
            }
        } else if (!alarmaActiva || ahora.getHour() != horaAlarma || ahora.getMinute() != minutoAlarma) {
            ultimoMinutoDisparado = "";
        }
    }

    private void actualizarTextoHora() {
        actualizarTextoHora(LocalTime.now());
    }

    private void actualizarTextoHora(LocalTime ahora) {
        DateTimeFormatter formatter = formato24Horas
                ? DateTimeFormatter.ofPattern("HH:mm:ss")
                : DateTimeFormatter.ofPattern("hh:mm:ss a");
        setText(ahora.format(formatter));
    }

    // --- Listeners ---
    public void addAlarmaListener(AlarmaListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeAlarmaListener(AlarmaListener listener) {
        listeners.remove(listener);
    }

    protected void dispararAlarma(AlarmaEvent evento) {
        for (AlarmaListener listener : new ArrayList<>(listeners)) {
            listener.onAlarmaActivada(evento);
        }
    }

    // --- Propiedades públicas (Getters y Setters) ---
    public boolean isFormato24Horas() {
        return formato24Horas;
    }

    public void setFormato24Horas(boolean formato24Horas) {
        this.formato24Horas = formato24Horas;
        actualizarTextoHora();
    }

    public boolean isAlarmaActiva() {
        return alarmaActiva;
    }

    public void setAlarmaActiva(boolean alarmaActiva) {
        this.alarmaActiva = alarmaActiva;
        if (!alarmaActiva) {
            ultimoMinutoDisparado = "";
        }
    }

    public int getHoraAlarma() {
        return horaAlarma;
    }

    public void setHoraAlarma(int horaAlarma) {
        if (horaAlarma < 0 || horaAlarma > 23) {
            throw new IllegalArgumentException("La hora debe estar entre 0 y 23");
        }
        this.horaAlarma = horaAlarma;
        ultimoMinutoDisparado = "";
    }

    public int getMinutoAlarma() {
        return minutoAlarma;
    }

    public void setMinutoAlarma(int minutoAlarma) {
        if (minutoAlarma < 0 || minutoAlarma > 59) {
            throw new IllegalArgumentException("El minuto debe estar entre 0 y 59");
        }
        this.minutoAlarma = minutoAlarma;
        ultimoMinutoDisparado = "";
    }

    public String getMensajeAlarma() {
        return mensajeAlarma;
    }

    public void setMensajeAlarma(String mensajeAlarma) {
        this.mensajeAlarma = mensajeAlarma;
    }
}

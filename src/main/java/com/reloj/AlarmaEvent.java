/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author MrDeivid367
 */
package com.reloj;

import java.util.EventObject;

public class AlarmaEvent extends EventObject {
    private final String mensaje;
    private final int hora;
    private final int minuto;

    public AlarmaEvent(Object source, String mensaje, int hora, int minuto) {
        super(source);
        this.mensaje = mensaje;
        this.hora = hora;
        this.minuto = minuto;
    }

    public String getMensaje() {
        return mensaje;
    }

    public int getHora() {
        return hora;
    }

    public int getMinuto() {
        return minuto;
    }
}

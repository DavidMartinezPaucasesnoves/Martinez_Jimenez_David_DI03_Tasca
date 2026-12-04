/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.reloj;

/**
 *
 * @author MrDeivid367
 */

import java.util.EventListener;

public interface AlarmaListener extends EventListener {
    void onAlarmaActivada(AlarmaEvent evento);
}

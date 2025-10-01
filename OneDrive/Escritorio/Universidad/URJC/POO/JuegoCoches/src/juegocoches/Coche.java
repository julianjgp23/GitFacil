/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package juegocoches;

/**
 *
 * @author jgarp
 */
public class Coche {
    boolean enMarcha = false;
    int velocidad;
    Rueda ruedaRepuesto = new Rueda();
    void parar() {
        velocidad = 0;
        enMarcha = false;
 }
    void acelerar(int incremento) {
        enMarcha = true;
        velocidad += incremento;
 }
    int dameVelocidad() {
    return velocidad;
 }

}

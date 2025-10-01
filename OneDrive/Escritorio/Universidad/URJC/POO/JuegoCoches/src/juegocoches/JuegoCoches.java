/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package juegocoches;

/**
 *
 * @author jgarp
 */
public class JuegoCoches {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Coche coche1 = new Coche();
        Coche coche2 = new Coche();
        Coche coche3 = coche1;
        coche1.acelerar(10);
        coche2.acelerar(20);
        coche3.parar();
    }
    
}

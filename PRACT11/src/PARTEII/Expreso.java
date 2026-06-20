/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PARTEII;

public class Expreso extends Cafe {

    public Expreso(char tamanio) {
        descripcion = "Cafe Expreso";
        this.tamanio = tamanio;
    }

    @Override
    public double costo() {

        switch (tamanio) {
            case 'M':
                return 2.09;
            case 'G':
                return 2.15;
            default:
                return 1.99;
        }
    }
}
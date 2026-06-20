/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PARTEII;

public class Batido extends Cafe {

    public Batido(char tamanio) {
        descripcion = "Cafe Batido";
        this.tamanio = tamanio;
    }

    @Override
    public double costo() {

        switch (tamanio) {
            case 'M':
                return 0.99;
            case 'G':
                return 1.09;
            default:
                return 0.89;
        }
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PARTEII;

public class Descafeinado extends Cafe {

    public Descafeinado(char tamanio) {
        descripcion = "Cafe Descafeinado";
        this.tamanio = tamanio;
    }

    @Override
    public double costo() {

        switch (tamanio) {
            case 'M':
                return 1.15;
            case 'G':
                return 1.25;
            default:
                return 1.05;
        }
    }
}

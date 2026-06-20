/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PARTEII;

public class TostadoNegro extends Cafe {

    public TostadoNegro(char tamanio) {
        descripcion = "Cafe Tostado Negro";
        this.tamanio = tamanio;
    }

    @Override
    public double costo() {

        switch (tamanio) {
            case 'M':
                return 1.09;
            case 'G':
                return 1.19;
            default:
                return 0.99;
        }
    }
}

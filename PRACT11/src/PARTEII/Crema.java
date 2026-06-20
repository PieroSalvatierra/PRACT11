/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PARTEII;

public class Crema extends DecoradorComplemento {

    Cafe cafe;

    public Crema(Cafe cafe) {
        this.cafe = cafe;
    }

    @Override
    public String getDescripcion() {
        return cafe.getDescripcion() + ", Crema";
    }

    @Override
    public double costo() {

        double extra = 0;

        switch (cafe.getTamanio()) {
            case 'M':
                extra = 0.15;
                break;
            case 'G':
                extra = 0.20;
                break;
            default:
                extra = 0.10;
        }

        return cafe.costo() + extra;
    }
}

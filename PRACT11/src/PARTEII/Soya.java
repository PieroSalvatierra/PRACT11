/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PARTEII;

public class Soya extends DecoradorComplemento {

    Cafe cafe;

    public Soya(Cafe cafe) {
        this.cafe = cafe;
    }

    @Override
    public String getDescripcion() {
        return cafe.getDescripcion() + ", Soya";
    }

    @Override
    public double costo() {

        double extra = 0;

        switch (cafe.getTamanio()) {
            case 'M':
                extra = 0.20;
                break;
            case 'G':
                extra = 0.25;
                break;
            default:
                extra = 0.15;
        }

        return cafe.costo() + extra;
    }
}
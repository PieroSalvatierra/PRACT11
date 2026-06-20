/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PARTEII;

public abstract class Cafe {

    String descripcion = "Cafe";
    protected char tamanio;

    public Cafe() {
        tamanio = 'N';
    }

    public String getDescripcion() {
        return descripcion;
    }

    public char getTamanio() {
        return tamanio;
    }

    public void setTamanio(char tamanio) {
        this.tamanio = tamanio;
    }

    public abstract double costo();
}

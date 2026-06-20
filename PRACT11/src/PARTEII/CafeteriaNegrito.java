/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PARTEII;

public class CafeteriaNegrito {

    public static void main(String[] args) {

        Cafe pedido1 = new Expreso('G');

        System.out.println(pedido1.getDescripcion());
        System.out.printf("Total: $ %.2f%n", pedido1.costo());

        Cafe pedido2 = new TostadoNegro('M');
        pedido2 = new Moca(pedido2);
        pedido2 = new Crema(pedido2);

        System.out.println();
        System.out.println(pedido2.getDescripcion());
        System.out.printf("Total: $ %.2f%n", pedido2.costo());

        Cafe pedido3 = new Batido('G');
        pedido3 = new Soya(pedido3);
        pedido3 = new Moca(pedido3);
        pedido3 = new Moca(pedido3);
        pedido3 = new Crema(pedido3);

        System.out.println();
        System.out.println(pedido3.getDescripcion());
        System.out.printf("Total: $ %.2f%n", pedido3.costo());
    }
}
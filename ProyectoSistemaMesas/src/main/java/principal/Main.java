/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package principal;

import modelo.Mesa;
import modelo.Pedido;
import modelo.Producto;

/**
 *
 * @author Usuario
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println("  SISTEMA DE GESTION DE MESAS DE RESTAURANTE");
        System.out.println("==================================================\n");

        Producto plato1 = new Producto("P01", "Bandeja Paisa", 28000.0);
        Producto bebida1 = new Producto("B01", "Jugo Natural", 7000.0);

        Mesa mesa1 = new Mesa(1, 4);
        Mesa mesa2 = new Mesa(2, 2);

        System.out.println("--- ESTADO INICIAL DEL SALON ---");
        mesa1.mostrarDetalleMesa();
        mesa2.mostrarDetalleMesa();

        System.out.println("\n>>> Asignando clientes y pedido a la Mesa 1...");
        Pedido pedidoMesa1 = new Pedido(101, plato1, 2);
        boolean asignada = mesa1.asignarPedido(pedidoMesa1);

        if (asignada) {
            System.out.println(" Pedido asignado exitosamente a la Mesa 1.");
        } else {
            System.out.println(" La Mesa 1 no se encuentra disponible.");
        }

        System.out.println("\n--- ESTADO TRAS ASIGNAR CONSUMO ---");
        mesa1.mostrarDetalleMesa();
        mesa2.mostrarDetalleMesa();

        System.out.println("\n>>> Cobrando cuenta y liberando la Mesa 1...");
        mesa1.liberar();

        System.out.println("\n--- ESTADO FINAL ---");
        mesa1.mostrarDetalleMesa();
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Usuario
 */
public class Mesa {
    private int numeroMesa;
    private int capacidad;
    private boolean disponible;
    private Pedido pedidoActual;

    public Mesa(int numeroMesa, int capacidad) {
        this.numeroMesa = numeroMesa;
        this.capacidad = capacidad;
        this.disponible = true;
        this.pedidoActual = null;
    }

    public boolean asignarPedido(Pedido pedido) {
        if (this.disponible) {
            this.pedidoActual = pedido;
            this.disponible = false;
            return true;
        }
        return false;
    }

    public void liberar() {
        this.pedidoActual = null;
        this.disponible = true;
    }

    public boolean estaDisponible() {
        return disponible;
    }

    public void mostrarDetalleMesa() {
        System.out.println("----------------------------------------------");
        System.out.println("Mesa #: " + numeroMesa + " (Capacidad: " + capacidad + " personas)");
        System.out.println("Estado actual: " + (disponible ? "DISPONIBLE" : "OCUPADA"));
        
        if (!disponible && pedidoActual != null) {
            System.out.println("Detalle del consumo asociado:");
            pedidoActual.mostrarDetalle();
        } else {
            System.out.println("No tiene consumo activo.");
        }
        System.out.println("----------------------------------------------");
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public Pedido getPedidoActual() {
        return pedidoActual;
    }
}

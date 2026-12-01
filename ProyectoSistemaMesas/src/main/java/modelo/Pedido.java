/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author Usuario
 */
public class Pedido {
    private int numeroPedido;
    private int cantidad;
    private Producto producto;

    public Pedido(int numeroPedido, Producto producto, int cantidad) {
        this.numeroPedido = numeroPedido;
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public double calcularTotal() {
        return producto.getPrecio() * cantidad;
    }

    public void mostrarDetalle() {
        System.out.println("  - Pedido #: " + numeroPedido);
        System.out.println("  - Consumo: " + producto.getNombre() + " x" + cantidad);
        System.out.println("  - Total a pagar: $" + calcularTotal());
    }

    public int getNumeroPedido() {
        return numeroPedido;
    }

    public int getCantidad() {
        return cantidad;
    }

    public Producto getProducto() {
        return producto;
    }
}

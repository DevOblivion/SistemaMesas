
package modelo;

/**
 *
 * @author Oblivion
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
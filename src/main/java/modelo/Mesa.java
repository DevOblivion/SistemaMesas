
package modelo;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Oblivion
 */
public class Mesa {
    private int numeroMesa;
    private int capacidad;
    private boolean disponible;
    private List<Pedido> pedidos;

    public Mesa(int numeroMesa, int capacidad) {
        this(numeroMesa, capacidad, true);
    }

    public Mesa(int numeroMesa, int capacidad, boolean disponible) {
        this.numeroMesa = numeroMesa;
        this.capacidad = capacidad;
        this.disponible = disponible;
        this.pedidos = new ArrayList<>();
    }

    public boolean asignarPedido(Pedido pedido) {
        if (pedido == null) return false;
        pedidos.add(pedido);
        disponible = false;
        return true;
    }

    public void liberar() {
        pedidos.clear();
        disponible = true;
    }

    public boolean estaDisponible() {
        return disponible;
    }

    public void establecerDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public List<Pedido> getPedidos() {
        return pedidos;
    }

    public Pedido getPedidoActual() {
        return pedidos.isEmpty() ? null : pedidos.get(pedidos.size() - 1);
    }

    public void establecerPedidoActual(Pedido pedido) {
        if (pedido != null) {
            pedidos.add(pedido);
            disponible = false;
        }
    }

    public double calcularTotal() {
        double total = 0;
        for (Pedido p : pedidos) total += p.calcularTotal();
        return total;
    }
}
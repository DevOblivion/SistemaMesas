package dao;

import modelo.Mesa;
import modelo.Pedido;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 *
 * @author Oblivion
 */
public class MesaDAO implements IMesaDAO {

    private final List<Mesa> mesas = new ArrayList<>();
    private int siguientePedido = 1;

    public MesaDAO() {
        mesas.add(new Mesa(1, 4));
        mesas.add(new Mesa(2, 2));
    }

    public List<Mesa> listarMesas() {
        List<Mesa> copia = new ArrayList<>(mesas);
        copia.sort(Comparator.comparingInt(Mesa::getNumeroMesa));
        return copia;
    }

    public boolean mesaExiste(int numeroMesa) {
        return buscar(numeroMesa) != null;
    }

    public boolean insertarMesa(Mesa mesa) {
        if (mesa == null || mesaExiste(mesa.getNumeroMesa())) return false;
        mesas.add(mesa);
        return true;
    }

    public boolean insertarMesaSiNoExiste(Mesa mesa) {
        if (mesaExiste(mesa.getNumeroMesa())) return false;
        mesas.add(mesa);
        return true;
    }

    public boolean asignarPedido(int numeroMesa, Pedido pedido) {
        Mesa mesa = buscar(numeroMesa);
        if (mesa == null || pedido == null) return false;
        mesa.asignarPedido(pedido);
        if (pedido.getNumeroPedido() >= siguientePedido) {
            siguientePedido = pedido.getNumeroPedido() + 1;
        }
        return true;
    }

    public void liberarMesa(int numeroMesa) {
        Mesa mesa = buscar(numeroMesa);
        if (mesa != null) {
            mesa.liberar();
        }
    }

    public boolean eliminarMesa(int numeroMesa) {
        Mesa mesa = buscar(numeroMesa);
        if (mesa == null) return false;
        mesas.remove(mesa);
        return true;
    }

    public boolean modificarCapacidad(int numeroMesa, int nuevaCapacidad) {
        if (nuevaCapacidad <= 0) return false;
        Mesa mesa = buscar(numeroMesa);
        if (mesa == null) return false;
        mesa.setCapacidad(nuevaCapacidad);
        return true;
    }

    public int siguienteNumeroPedido() {
        int max = 0;
        for (Mesa m : mesas) {
            for (Pedido p : m.getPedidos()) {
                if (p.getNumeroPedido() > max) {
                    max = p.getNumeroPedido();
                }
            }
        }
        if (max + 1 > siguientePedido) {
            siguientePedido = max + 1;
        }
        return siguientePedido++;
    }

    private Mesa buscar(int numeroMesa) {
        for (Mesa m : mesas) {
            if (m.getNumeroMesa() == numeroMesa) {
                return m;
            }
        }
        return null;
    }
}

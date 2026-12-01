
package controlador;

import dao.IMesaDAO;
import dao.IProductoDAO;
import modelo.Mesa;
import modelo.Pedido;
import modelo.Producto;
import java.util.List;

/**
 *
 * @author Oblivion
 */
public class ControladorRestaurante {
    private final IMesaDAO mesaDAO;
    private final IProductoDAO productoDAO;

    public ControladorRestaurante(IMesaDAO mesaDAO, IProductoDAO productoDAO) {
        this.mesaDAO = mesaDAO;
        this.productoDAO = productoDAO;
    }

    public List<Mesa> listarMesas() {
        return mesaDAO.listarMesas();
    }

    public List<Producto> listarProductos() {
        return productoDAO.listarProductos();
    }

    public boolean registrarMesa(int numero, int capacidad) {
        return mesaDAO.insertarMesaSiNoExiste(new Mesa(numero, capacidad));
    }

    public boolean asignarPedido(int numeroMesa, String codigoProducto, int cantidad) {
        Producto prod = null;
        for (Producto p : listarProductos()) {
            if (p.getCodigo().equals(codigoProducto)) {
                prod = p;
                break;
            }
        }
        if (prod == null) return false;
        int numeroPedido = mesaDAO.siguienteNumeroPedido();
        Pedido pedido = new Pedido(numeroPedido, prod, cantidad);
        return mesaDAO.asignarPedido(numeroMesa, pedido);
    }

    public boolean liberarMesa(int numeroMesa) {
        if (!mesaDAO.mesaExiste(numeroMesa)) {
            return false;
        }
        mesaDAO.liberarMesa(numeroMesa);
        return true;
    }

    public boolean registrarProducto(String codigo, String nombre, double precio) {
        return productoDAO.insertarProductoSiNoExiste(new Producto(codigo, nombre, precio));
    }

    public boolean eliminarProducto(String codigo) {
        for (Mesa m : mesaDAO.listarMesas()) {
            for (Pedido p : m.getPedidos()) {
                if (p.getProducto().getCodigo().equals(codigo)) {
                    return false;
                }
            }
        }
        return productoDAO.eliminarProducto(codigo);
    }

    public boolean modificarProducto(String codigo, String nombre, double precio) {
        return productoDAO.modificarProducto(codigo, nombre, precio);
    }

    public boolean eliminarMesa(int numero) {
        return mesaDAO.eliminarMesa(numero);
    }

    public boolean modificarCapacidad(int numero, int nuevaCapacidad) {
        return mesaDAO.modificarCapacidad(numero, nuevaCapacidad);
    }
}
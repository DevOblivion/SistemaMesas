package dao;

import modelo.Producto;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * 
 * 
 *
 * @author Oblivion
 */
public class ProductoDAO implements IProductoDAO {

    private final List<Producto> productos = new ArrayList<>();

    public ProductoDAO() {
        productos.add(new Producto("P01", "Bandeja Paisa", 28000.0));
        productos.add(new Producto("B01", "Jugo Natural", 7000.0));
    }

    public List<Producto> listarProductos() {
        List<Producto> copia = new ArrayList<>(productos);
        copia.sort(Comparator.comparing(Producto::getCodigo));
        return copia;
    }

    public boolean existeProducto(String codigo) {
        return buscar(codigo) != null;
    }

    public void insertarProducto(Producto producto) {
        if (producto == null || existeProducto(producto.getCodigo())) return;
        productos.add(producto);
    }

    public boolean insertarProductoSiNoExiste(Producto producto) {
        if (existeProducto(producto.getCodigo())) return false;
        productos.add(producto);
        return true;
    }

    public boolean eliminarProducto(String codigo) {
        Producto p = buscar(codigo);
        if (p == null) return false;
        productos.remove(p);
        return true;
    }

    public boolean modificarProducto(String codigo, String nombre, double precio) {
        Producto p = buscar(codigo);
        if (p == null) return false;
        p.setNombre(nombre);
        p.setPrecio(precio);
        return true;
    }

    private Producto buscar(String codigo) {
        for (Producto p : productos) {
            if (p.getCodigo().equals(codigo)) {
                return p;
            }
        }
        return null;
    }
}

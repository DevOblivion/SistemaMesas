package dao;

import modelo.Producto;
import java.util.List;

/**
 *
 * @author Oblivion
 */
public interface IProductoDAO {
    List<Producto> listarProductos();
    boolean insertarProductoSiNoExiste(Producto producto);
    boolean eliminarProducto(String codigo);
    boolean modificarProducto(String codigo, String nombre, double precio);
}

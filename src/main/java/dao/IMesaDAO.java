package dao;

import modelo.Mesa;
import modelo.Pedido;
import java.util.List;

/**
 *
 * @author Oblivion
 */
public interface IMesaDAO {
    List<Mesa> listarMesas();
    boolean insertarMesaSiNoExiste(Mesa mesa);
    boolean mesaExiste(int numeroMesa);
    boolean asignarPedido(int numeroMesa, Pedido pedido);
    void liberarMesa(int numeroMesa);
    boolean eliminarMesa(int numeroMesa);
    boolean modificarCapacidad(int numeroMesa, int nuevaCapacidad);
    int siguienteNumeroPedido();
}

package controlador;

import dao.ProductoDAO;
import java.util.List;
import modelo.Producto;

public class ProductoControlador {
    private final ProductoDAO productoDao;

    public ProductoControlador() {
        this.productoDao = new ProductoDAO();
    }

    public boolean registrarProducto(String nombre, String descripcion, int stock) {
        Producto producto = new Producto();
        producto.setNombre(nombre);
        producto.setDescripcion(descripcion);
        producto.setStock(stock);
        return productoDao.registrar(producto);
    }

    public boolean actualizarProducto(int id, String nombre, String descripcion, int stock) {
        Producto producto = new Producto(id, nombre, descripcion, stock);
        return productoDao.actualizar(producto);
    }

    public boolean eliminarProducto(int id) {
        return productoDao.eliminar(id);
    }

    public List<Producto> listarProductos() {
        return productoDao.listar();
    }
}
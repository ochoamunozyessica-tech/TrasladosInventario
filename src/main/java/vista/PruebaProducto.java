package vista;

import dao.ProductoDAO;
import modelo.Producto;

public class PruebaProducto {
    public static void main(String[] args) {
        ProductoDAO dao = new ProductoDAO();
        // (id, nombre, descripcion, stock)
        Producto prod = new Producto(0, "Frijol", "Lima", 78);
        
  
        if (dao.registrar(prod)) {
            System.out.println("¡Prueba de registro exitosa!");
        } else {
            System.out.println("Fallo en la prueba de registro.");
        }
    }
}

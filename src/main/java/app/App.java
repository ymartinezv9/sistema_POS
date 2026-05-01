/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package app;

import dao.ProductoDao;
import java.sql.SQLException;
import java.util.List;
import model.Producto;

/**
 *
 * @author ymart
 */
public class App {

    public static void main(String[] args) throws SQLException {

        Producto producto = new Producto();
        producto.setNombre("Producto ejemplo1");
        producto.setDescripcion("Prueba de insercion del primer producto");
        producto.setPrecio(1234.99);
        producto.setStock(100);
        producto.setCategoriaId(1);
        producto.setActivo(true);

        ProductoDao dao = new ProductoDao();
        dao.insertar(producto);


        List<Producto> productos = dao.listar();

        for (Producto p : productos) {
            System.out.println(p.getNombre() + " Q" + p.getPrecio());
        }

        Producto p = new Producto();
        p.setId(1);
        p.setNombre("Teclado RGB");
        p.setDescripcion("Teclado mecánico actualizado");
        p.setPrecio(300.00);
        p.setStock(8);
        p.setCategoriaId(1);
        p.setActivo(true);        
        
        
        dao.inhabilitar(1);
    }
}

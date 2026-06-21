/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.ups.carrito.controllers;

import ec.edu.ups.carrito.dao.ProductoDAO;
import ec.edu.ups.carrito.models.Producto;
import ec.edu.ups.carrito.views.ActualizarProductoView;
import ec.edu.ups.carrito.views.BuscarProductoView;
import ec.edu.ups.carrito.views.CrearProductoView;
import ec.edu.ups.carrito.views.EliminarProductoView;
import ec.edu.ups.carrito.views.ListarProductosView;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;

/**
 *
 * @author DELL
 */
public class ProductoController {

    private ProductoDAO productoDAO;
    private CrearProductoView crearProductoView;
    private BuscarProductoView buscarProductoView;
    private ActualizarProductoView actualizarProductoView;
    private EliminarProductoView eliminarProductoView;
    private ListarProductosView listarProductosView;

    public ProductoController(CrearProductoView crearProductoView, BuscarProductoView buscarProductoView,ActualizarProductoView actualizarProductoView, EliminarProductoView eliminarProductoView,ListarProductosView listarProductosView, ProductoDAO productoDAO) {
        this.crearProductoView = crearProductoView;
        this.buscarProductoView = buscarProductoView;
        this.actualizarProductoView = actualizarProductoView;
        this.eliminarProductoView = eliminarProductoView;
        this.listarProductosView = listarProductosView;
        this.productoDAO = productoDAO;
        configurarEventosCrearProducto();
        configurarEventosBuscarProducto();
        configurarEventosActualizarProducto();
        configurarEventosEliminarProducto();
        configurarEventosListarProductos();
    }

    public void crearProducto() {
        int codigo = Integer.parseInt(crearProductoView.getTxtCodigo().getText());
        String nombre = crearProductoView.getTxtNombre().getText();
        double precio = Double.parseDouble(crearProductoView.getTxtPrecio().getText());

        Producto producto = new Producto(codigo, nombre, precio);
        productoDAO.crear(producto);
        crearProductoView.mostrarInformacion("Producto creado exitosamente!!");
    }

    public void configurarEventosCrearProducto() {
        crearProductoView.getBtnAceptar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                crearProducto();
            }
        });
    }

    public void buscarProducto() {
        int codigo = Integer.parseInt(buscarProductoView.getTxtCodigo().getText());
        Producto producto = productoDAO.buscar(codigo);
        if (producto != null) {
            buscarProductoView.getTxtNombre().setText(producto.getNombre());
            buscarProductoView.getTxtPrecio().setText(String.valueOf(producto.getPrecio()));
        } else {
            buscarProductoView.mostrarInformacion("Producto no encontrado");
        }
    }

    public void configurarEventosBuscarProducto() {
        buscarProductoView.getBtnBuscar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarProducto();
            }
        });
    }

    public void buscarProductoActualizar() {
        int codigo = Integer.parseInt(actualizarProductoView.getTxtCodigo().getText());
        Producto producto = productoDAO.buscar(codigo);
        if (producto != null) {
            actualizarProductoView.getTxtNombre().setText(producto.getNombre());
            actualizarProductoView.getTxtPrecio().setText(String.valueOf(producto.getPrecio()));
        } else {
            actualizarProductoView.mostrarInformacion("Producto no encontrado");
        }
    }

    public void actualizarProducto() {
        int codigo = Integer.parseInt(actualizarProductoView.getTxtCodigo().getText());
        String nombre = actualizarProductoView.getTxtNombre().getText();

        double precio = Double.parseDouble(actualizarProductoView.getTxtPrecio().getText());
        Producto producto = new Producto(codigo, nombre, precio);
        productoDAO.actualizar(producto);
        actualizarProductoView.mostrarInformacion("Producto actualizado correctamente");
    }

    public void configurarEventosActualizarProducto() {
        actualizarProductoView.getBtnBuscar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarProductoActualizar();
            }
        });
        actualizarProductoView.getBtnActualizar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                actualizarProducto();
            }
        });
    }
    
    
    public void buscarProductoEliminar() {
        int codigo = Integer.parseInt(eliminarProductoView.getTxtCodigo().getText());
        Producto producto = productoDAO.buscar(codigo);
        if (producto != null) {
            eliminarProductoView.getTxtNombre().setText(producto.getNombre());
            eliminarProductoView.getTxtPrecio().setText(String.valueOf(producto.getPrecio()));
        } else {
            eliminarProductoView.mostrarInformacion("Producto no encontrado");
        }
    }
    
    public void eliminarProducto(){
        int codigo = Integer.parseInt(eliminarProductoView.getTxtCodigo().getText());
        int opcion = eliminarProductoView.confirmarEliminacion();

        if(opcion == JOptionPane.YES_OPTION){
            productoDAO.eliminar(codigo);
            eliminarProductoView.mostrarInformacion("Producto eliminado correctamente");
        }
    }
    
    public void configurarEventosEliminarProducto(){
        eliminarProductoView.getBtnBuscar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                buscarProductoEliminar();
            }
        });
        eliminarProductoView.getBtnEliminar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                eliminarProducto();
            }
        });
    }

    public void listarProductos(){
        List<Producto> productos = productoDAO.listar();
        listarProductosView.cargarDatos(productos);
        
    }
    
    public void configurarEventosListarProductos() {
        listarProductosView.getBtnListar().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                listarProductos();
            }
        });
    }
}

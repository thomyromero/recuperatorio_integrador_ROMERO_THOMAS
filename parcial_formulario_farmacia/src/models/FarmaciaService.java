package models;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ElThomy
 */
import exceptions.ValidacionProductoException; 
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FarmaciaService {

    private static final String NOMBRE_ARCHIVO = "datos_farmacia.dat";
    private List<ProductoFarmaceutico> listaProductos;

    public FarmaciaService() {
        this.listaProductos = cargarProductos();
    }

    
    public List<ProductoFarmaceutico> getListaProductos() { return listaProductos; }

    public void agregarProducto(ProductoFarmaceutico p) throws ValidacionProductoException {
    
        for (ProductoFarmaceutico productoExistente : listaProductos) {
            if (productoExistente.getNombreComercial().equalsIgnoreCase(p.getNombreComercial()) &&
                productoExistente.getDosis().equalsIgnoreCase(p.getDosis())) {
                throw new ValidacionProductoException("Ya existe un producto con el mismo nombre y dosis.");
            }
        }
        
        this.listaProductos.add(p);
        guardarProductos(); 
    }

    // ** LOS Metodos sw modificarProducto y eliminarProducto, no cambian) **
    public void modificarProducto(ProductoFarmaceutico productoViejo, ProductoFarmaceutico productoNuevo) {
        int indice = this.listaProductos.indexOf(productoViejo);
        if (indice != -1) {
            this.listaProductos.set(indice, productoNuevo);
            guardarProductos(); 
        }
    }
    public void eliminarProducto(ProductoFarmaceutico p) {
        this.listaProductos.remove(p);
        guardarProductos(); 
    }

    // *** serializacion ****
    private void guardarProductos() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(NOMBRE_ARCHIVO))) {
            oos.writeObject(this.listaProductos);
        } catch (IOException e) {
            System.err.println("Error al guardar los datos: " + e.getMessage());
        }
    }

    private List<ProductoFarmaceutico> cargarProductos() {
        File archivo = new File(NOMBRE_ARCHIVO);
        if (!archivo.exists()) {
            return new ArrayList<>(); 
        }

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(NOMBRE_ARCHIVO))) {
            @SuppressWarnings("sin checkear")
            List<ProductoFarmaceutico> listaCargada = (List<ProductoFarmaceutico>) ois.readObject();
            return listaCargada;
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error al cargar los datos. Se iniciará con una lista vacía.");
            return new ArrayList<>(); 
        }
    }
}

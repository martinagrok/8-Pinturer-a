package Pintureria;
import java.util.ArrayList;

public class Proveedor {
private	ArrayList<String> producto;
private String nombreProveedor, telefono;

//Constructor
public Proveedor(String nombreProveedor, String telefono) {
	this.nombreProveedor = nombreProveedor;
	this.telefono = telefono;
	this.producto = new ArrayList<>();}

//Getters y setters
public String getNombreProveedor() {
	return nombreProveedor;}
public void setNombreProveedor(String nombreProveedor) {
	this.nombreProveedor = nombreProveedor;}

public String getTelefono() {
	return telefono;}
public void setTelefono(String telefono) {
	this.telefono = telefono;}


//Métodos
public void agregarProducto(String p) { //nueva variable
	producto.add(p);}

public void mostrarProducto() {
	System.out.println(producto);}

public void buscarProducto(String p) {
	 boolean encontrado = false;
     for (String prod : producto) {
         if (prod.toLowerCase().contains(p.toLowerCase())) {
             System.out.println("Producto encontrado: " + prod);
             encontrado = true;}
     }
}

public void eliminarProducto(String p) {
	producto.remove(p);
}
public ArrayList<String> getProductos() {
    return producto;
}
	
	
	
	
	
	
	
	
	
	
	
	
}

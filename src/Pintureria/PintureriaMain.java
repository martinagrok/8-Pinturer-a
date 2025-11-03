package Pintureria;
import java.util.Scanner;
import java.util.ArrayList;

public class PintureriaMain {
	private	ArrayList<Proveedor> proveedor;

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);
		ArrayList<Proveedor> proveedores = new ArrayList<>();
		// TODO Auto-generated method stub
	int rta1, rta2;
	int i, indice, precioProd;
	String nombre, telefono, nombreProd, colorProd;
		
	System.out.println("BIENVENIDO");
	do {
	System.out.println("Para continuar elija una de las siguientes opciones");
	System.out.println("1) Agregar proveedor");
	System.out.println("2) Agregar producto a un proveedor");
	System.out.println("3) Mostrar proveedores y productos");
	System.out.println("4) Buscar producto");
	System.out.println("5) Modificar precio");
	System.out.println("6) Eliminar producto");
	System.out.println("7) Salir");
	rta1 = sc.nextInt();
	sc.nextLine();
	switch (rta1) {
		case 1:  //Agregar proveedor
	System.out.println("Ingrese el nombre del proveedor");
	nombre=sc.nextLine();
	System.out.println("Ingrese el teléfono del proveedor");
	telefono=sc.nextLine();
	
	Proveedor nuevoProveedor = new Proveedor(nombre, telefono);
	proveedores.add(nuevoProveedor);
	System.out.println("El proveedor ha sido agregado.");
		break;
		
		case 2: //Agregar producto a un proveedor
			if (proveedores.isEmpty()) { //Verificar que la lista no esté vacía
				System.out.println("No hay proveedores cargados.");} 
			System.out.println("Elija el número de proveedor");
			for (i=0; i<proveedores.size(); i++) {
				System.out.println((i+1) + ") " + proveedores.get(i).getNombreProveedor());}
			indice=sc.nextInt()-1; 
			if (indice<0 || indice >proveedores.size()) { //Verificar que el número esté dentro de la lista
				System.out.println("Opción no válida");
			}
			Proveedor proveedorSeleccionado = proveedores.get(indice);
			
			System.out.println("Nombre del producto:"); //Agregar producto
			nombreProd=sc.nextLine();
			sc.nextLine();
			System.out.println("Color del producto:"); //Agregar color
			colorProd=sc.nextLine();
			System.out.println("Precio del producto:"); //Agregar precio
			precioProd=sc.nextInt();
			
			String infoProd= nombreProd+ colorProd+ precioProd;
			proveedorSeleccionado.agregarProducto(infoProd);
			System.out.println("Producto " + nombreProd + "agregado correctamente a " + proveedorSeleccionado.getNombreProveedor());
			
		break;
		
		case 3: //Mostrar proveedores y productoss
			for (Proveedor p : proveedores ) {
				System.out.println("Nombre: " + p.getNombreProveedor() + ". Teléfono: " + p.getTelefono());
			}
		break;
		
		case 4: //Buscar productos
			System.out.println("Ingrese el nombre del producto a buscar:");
		    String buscarProd = sc.nextLine().toLowerCase();
		    boolean encontrado = false;
		    for (Proveedor p : proveedores) {
		    	System.out.println("Buscando en" + p.getNombreProveedor());
		                 p.buscarProducto(buscarProd);}
		       
	
		    if (!encontrado) {
		        System.out.println("Producto no encontrado.");}
		break;
	
		case 5: //Modificar precios
			 System.out.println("Ingrese el nombre del producto a modificar:");
			 String prodAModificar = sc.nextLine();
			 boolean modificado = false;
			  for (Proveedor p : proveedores) {
				   ArrayList<String> lista = p.getProductos();
                   for (int j = 0; j < lista.size(); j++) {
                	   String prod = lista.get(j);
                       if (prod.toLowerCase().contains(prodAModificar.toLowerCase())) {
                           System.out.println("Producto encontrado: " + prod);
                           System.out.println("Ingrese el nuevo precio:");
                           double nuevoPrecio = sc.nextDouble();
                           sc.nextLine();
                           // Reemplazo el precio 
               
                           String nuevo = prod.replaceAll("Precio: \\$[0-9.]+", "Precio: $" + nuevoPrecio);
                           lista.set(j, nuevo);
                           System.out.println("Precio actualizado.");
                           modificado = true;}
                   }
			        }
	
		if(!modificado) {
		System.out.println("No se encontró el producto");}
		break;
		
		case 6: //Eliminar productos
			 System.out.println("Ingrese el nombre del producto a eliminar:");
			    String prodAEliminar = sc.nextLine();
			    for (Proveedor p : proveedores) {
			        p.getProductos().removeIf(prod -> prod.toLowerCase().contains(prodAEliminar.toLowerCase()));
			    }
			    System.out.println("Producto eliminado.");
			    break;
		
		case 7: //Salir.
		System.out.println("Saliendo...");
		break;
		
		default:
		System.out.println("Opción no válida.");	
		break;}
		
	}while (rta1 !=7);
	
	

	
		
	
	
		
		
		
		
	

}
}

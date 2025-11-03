package Pintureria;

public class Producto {

private String nombreComercial, color;
private double precioLitro;

//Constructor
public Producto(String nombreComercial, String color, double precioLitro) {
	this.nombreComercial = nombreComercial;
	this.color = color;
	this.precioLitro = precioLitro;}


//Getters y setters
public String getNombreComercial() {
	return nombreComercial;}
public void setNombreComercial(String nombreComercial) {
	this.nombreComercial = nombreComercial;}

public String getColor() {
	return color;}
public void setColor(String color) {
	this.color = color;}

public double getPrecioLitro() {
	return precioLitro;}
public void setPrecioLitro(double precioLitro) {
	this.precioLitro = precioLitro;}

//Método
public void mostrar(){
	System.out.println("Nombre Comercial de la pintura: " + nombreComercial + ". Color: " + color + ". Precio por litro: $" + precioLitro);
}
	
	
}

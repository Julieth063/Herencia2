public class Vehiculo {
protected String marca;
protected int velocidad;
// Constructor de la clase base
public Vehiculo(String marca) {
this.marca = marca;
this.velocidad = 0; // Un vehículo nuevo empieza detenido
System.out.println("-> Constructor de Vehiculo ejecutado.");
}
public void acelerar(int cantidad) {
this.velocidad += cantidad;
System.out.println("El vehículo " + this.marca + " acelera.");
}
public String obtenerEstado() {
return "Marca: " + this.marca + ", Velocidad: " + this.velocidad + " km/h";
}
}

public class Coche extends Vehiculo {
private String modelo;
// Constructor de la subclase
public Coche(String marca, String modelo) {
// 1. LLAMADA AL CONSTRUCTOR PADRE (OBLIGATORIA)
// Le pasamos la 'marca' que el constructor de Vehiculo necesita.
super(marca);
this.modelo = modelo;
System.out.println("-> Constructor de Coche ejecutado.");
}
// 2. SOBRESCRITURA Y EXTENSIÓN DE UN MÉTODO
@Override
public String obtenerEstado() {
// Llamamos al método original del padre para no repetir código
String estadoBase = super.obtenerEstado();
// Añadimos la información específica del coche
return estadoBase + ", Modelo: " + this.modelo;
}
}

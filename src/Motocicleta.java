public class Motocicleta extends Vehiculo {
private int cilindrada; // Atributo específico de Motocicleta
// Constructor de la subclase
public Motocicleta(String marca, int cilindrada) {
// 1. LLAMADA OBLIGATORIA AL CONSTRUCTOR DEL PADRE
// Le pasamos la 'marca' que el constructor de Vehiculo necesita.
super(marca);
this.cilindrada = cilindrada;
System.out.println("-> Constructor de Motocicleta ejecutado.");
}
// 2. MÉTODO ÚNICO DE ESTA SUBCLASE
public void hacerWilly() {
System.out.println("¡La motocicleta " + this.marca + " está haciendo un willy!");
}
// 3. SOBRESCRITURA Y EXTENSIÓN DE UN MÉTODO DEL PADRE
@Override
public String obtenerEstado() {
// Reutilizamos la lógica del padre para obtener la información base
String estadoBase = super.obtenerEstado();
// Y le añadimos los detalles específicos de la motocicleta
return estadoBase + ", Cilindrada: " + this.cilindrada + "cc";
}
}

package GestionJugadores;

public class Jugador implements Comparable<Jugador> {

	private String nombre, apellido;
	private int dni, puntos;
	
	//Objeto
	public Jugador(String nombre, String apellido, int dni, int puntos) {
		this.nombre = nombre;
		this.apellido = apellido;
		this.dni = dni;
		this.puntos = puntos;}
	
	//Getters y setters
	public String getNombre() {
		return nombre;}
	public void setNombre(String nombre) {
		this.nombre = nombre;}
	
	public String getApellido() {
		return apellido;}
	public void setApellido(String apellido) {
		this.apellido = apellido;}
	
	public int getDni() {
		return dni;}
	public void setDni(int dni) {
		this.dni = dni;}
	
	public int getPuntos() {
		return puntos;}
	public void setPuntos(int puntos) {
		this.puntos = puntos;}
	

	public int compareTo(Jugador otroJugador) {
		return Integer.compare(this.puntos, otroJugador.puntos);
	}
	
	
	
	
	
	
	
	
	
	
	
	
}


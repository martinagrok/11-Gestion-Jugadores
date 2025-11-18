package GestionJugadores;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.*;


public class JugadoresMain {
	private ArrayList<Jugador> jugador;

	public static void main(String[] args) {
		Scanner sc=new Scanner (System.in);	
		ArrayList<Jugador> jugadores = new ArrayList<>();
		HashSet<Integer> dni2 = new HashSet<>();
		HashMap<Integer, Jugador> player = new HashMap<>();
		int rta1, puntos, i, dniBuscado;
		String nombre, apellido;
		System.out.println("---BIENVENIDO---");
		System.out.println("Para continuar elija una de las siguientes opciones");
		do {
		System.out.println("1) Agregar nuevo jugador");
		System.out.println("2) Mostrar jugadores por orden alfabético");
		System.out.println("3) Mostrar jugadores según puntaje");
		System.out.println("4) Buscar jugador");
		System.out.println("5) Salir");
		
		rta1=sc.nextInt();
		sc.nextLine();
		switch (rta1) {
		case 1: //Agregar nuevo jugador
			
			System.out.println("Nombre:");
			nombre=sc.nextLine();
			System.out.println("Apellido:");
			apellido=sc.nextLine();
			System.out.println("DNI:");
			int dni=sc.nextInt();
			if (dni2.contains(dni)) {
				System.out.println("Ese número de DNI ya existe");
			}
			dni2.add(dni);
			System.out.println("Cantidad de puntos:");
			puntos=sc.nextInt();
			
			Jugador nuevoJugador = new Jugador (nombre, apellido, dni, puntos);
			jugadores.add(nuevoJugador);
			player.put(dni, nuevoJugador);
			System.out.println("Se ha agregado el jugador");
			break;	
			
		case 2: //Mostrar jugadores por orden alfabético
			if (jugadores.isEmpty()) {
				System.out.println("No hay jugadores en la lista");
			}
			for (i=0; i<jugadores.size(); i++) {
				System.out.println((i+1) + ")" + jugadores.get(i).getNombre() + jugadores.get(i).getApellido());  ;
			}
			break;
		
		case 3: // Mostrar jugadores según puntaje
			if (jugadores.isEmpty()) {
				System.out.println("No hay jugadores en la lista");
			}
			Collections.sort(jugadores);
			for (Jugador j : jugadores) {
				System.out.println(j.getNombre() + " " + j.getApellido() + " " + "Puntos: " + j.getPuntos());
			}
			break;
			
		case 4: // Buscar jugador
			if (jugadores.isEmpty()) {
				System.out.println("No hay jugadores en la lista");
			}
			System.out.println("Ingrese el DNI del jugador");
			dniBuscado=sc.nextInt();
			sc.nextLine();
			
			if(player.containsKey(dniBuscado)) {
			Jugador encontrado = player.get(dniBuscado);
			System.out.println(encontrado.getNombre() + "" + encontrado.getApellido() + " Puntos:" + encontrado.getPuntos());
			}else System.out.println("No existe jugador con ese DNI");
			break;
			
		case 5: //Salir
			System.out.println("Saliendo...");
			break;
			
		default: //Inválido
			System.out.println("Opción inválida. Ingrese una de las siguientes opciones:");}
			
		}while (rta1!=5);
			
			 
			
			
			
			
			
			
			
		
		
		
		
		
		
		
		
		
		
		
	sc.close();	
	}

}

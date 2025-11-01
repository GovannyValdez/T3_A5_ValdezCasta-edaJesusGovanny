
import java.util.Scanner;

class Nodo {

	private double temperatura;
	private String fecha;
	private Nodo nodoSiguiente;

	public Nodo() {
		
	}

	public Nodo(double temperatura, String fecha) {
		this.temperatura = temperatura;
		this.fecha = fecha;
	}

	public double getTemperatura() {
		return temperatura;
	}

	public void setTemperatura(double temperatura) {
		this.temperatura = temperatura;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public Nodo getNodoSiguiente() {
		return nodoSiguiente;
	}

	public void setNodoSiguiente(Nodo nodoSiguiente) {
		this.nodoSiguiente = nodoSiguiente;
	}

	@Override
	public String toString() {
		return "[" + temperatura + "°C - " + fecha + "]";
	}
}



class ListaEnlazada {

	private Nodo nodoInicio;
	private Nodo nodoFin;
	private int cantidad; 

	public ListaEnlazada() {
		
		nodoInicio = nodoFin = null;
		cantidad = 0;
	}

	public boolean listaVacia() {
		return nodoInicio == null;
	}

	
	public void agregarTemperatura(double temperatura, String fecha) {
		Nodo nuevoNodo = new Nodo(temperatura, fecha);

		if (listaVacia()) {
			nodoInicio = nodoFin = nuevoNodo;
			
		} else {
			
			nodoFin.setNodoSiguiente(nuevoNodo);
			
			nodoFin = nuevoNodo;
		}

		cantidad++;
		System.out.println("Temperatura registrada correctamente.");
		
		
	}

	
	public void mostrarElementos() {
		
		
		if (listaVacia()) {
			System.out.println("La lista está vacía.");
			return;
		}

		
		
		Nodo nodoActual = nodoInicio;
		while (nodoActual != null) {
			
			
			
			System.out.print(nodoActual.toString() + " ==> ");
			nodoActual = nodoActual.getNodoSiguiente();
		}
		
		
		System.out.println("null");
		
	}

	public void mostrarCantidad() {
		System.out.println("Cantidad de temperaturas registradas: " + cantidad);
	}

	
	public void promedioEntreFechas(String fechaInicio, String fechaFin) {
		if (listaVacia()) {
			System.out.println("No hay temperaturas registradas.");
			return;
		}
		
		
		
		

		Nodo actual = nodoInicio;
		double suma = 0;
		int contador = 0;

		while (actual != null) {
			
			
			
			String fecha = actual.getFecha();
			
			if (fecha.compareTo(fechaInicio) >= 0 && fecha.compareTo(fechaFin) <= 0) {
				suma += actual.getTemperatura();
				contador++;
				
			}
			actual = actual.getNodoSiguiente();
		}
		
		

		if (contador == 0) {
			System.out.println("No hay registros en ese rango de fechas.");
			return;
		}

		
		
		
		double promedio = suma / contador;
		System.out.println("Promedio de temperaturas: " + promedio + "°C");
		mostrarNivel(promedio);
		
		
		
	}

	
	private void mostrarNivel(double temp) {
		
		
		if (temp >= 0 && temp <= 10) {
			
			System.out.println("Nivel: Congelacion");
		} else if (temp >= 11 && temp <= 20) {
			
			System.out.println("Nivel: Frio");
			
		} else if (temp >= 21 && temp <= 30) {
			
			System.out.println("Nivel: Normal");
		} else if (temp >= 31) {
			
			System.out.println("Nivel: Alta");
		}
	}
}



public class PruebaListaEnlazada {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		ListaEnlazada lista = new ListaEnlazada();
		
		
		int opcion;

		do {
			
			
			System.out.println("\n--- MENUTEMPERATURAS ---");
			System.out.println("1. Registrar temperatura");
			System.out.println("2. Mostrar todas las temperaturas");
			System.out.println("3. Mostrar promedio entre rango de fechas");
			System.out.println("4. Salir");
			System.out.print("Elige una opcion: ");
			opcion = sc.nextInt();
			sc.nextLine();

			switch (opcion) {
				case 1:
					
					
					System.out.print("Ingresa la temperatura: ");
					double temp = sc.nextDouble();
					sc.nextLine();
					System.out.print("Ingresa la fecha (YYYY-MM-DD): ");
					String fecha = sc.nextLine();
					lista.agregarTemperatura(temp, fecha);
					break;

					
					
					
					
				case 2:
					
					lista.mostrarElementos();
					lista.mostrarCantidad();
					break;

				case 3:
					System.out.print("Fecha de inicio (YYYY-MM-DD): ");
					String inicio = sc.nextLine();
					System.out.print("Fecha final (YYYY-MM-DD): ");
					String fin = sc.nextLine();
					lista.promedioEntreFechas(inicio, fin);
					break;

				case 4:
					System.out.println("Saliendo del programa...");
					break;

				default:
					System.out.println("Opcion no válida.");
			}

		} while (opcion != 4);

		
	}
}

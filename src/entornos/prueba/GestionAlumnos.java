package entornos.prueba;

import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class GestionAlumnos {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ArrayList<Alumno> listaA = new ArrayList<Alumno>();
		inicializa(listaA);
		muestraLista(listaA);
		//mustraListaPorCurso(listaA);
		System.out.println("");
		cambiarAlumno(listaA);
		muestraLista(listaA);
		System.out.println("Esto es una prueba en la rama secundaria");
	}
	
	public static void inicializa(ArrayList<Alumno> listaAlum) {
		Random rd = new Random();
		int vAux = 0;
		for(int i = 0; i < 10; i++) {
			vAux = rd.nextInt(2);
			if(vAux == 0) {
				DAM dam = new DAM ("alumno"+i);
				listaAlum.add(dam);
			}
			else {
				Daw daw = new Daw ("alumno"+i);
				listaAlum.add(daw);
			}
		}
	}
	
	public static void muestraLista(ArrayList<Alumno> lista) {
		System.out.println(lista.toString());
	}
	
	public static void mustraListaPorCurso(ArrayList<Alumno> lista) {
		Scanner sc = new Scanner(System.in);
		String cadena = "";
		System.out.print("Por favor, elija un curso (Dam/Daw) para mostrar sus alumnos: ");
		cadena = sc.nextLine().toLowerCase();
		
		switch(cadena) {
		case "dam":
			for(Alumno a : lista) {
				if (a instanceof DAM) {
					System.out.println(a.toString());
				}
			}
			break;
		case "daw":
			for(Alumno a : lista) {
				if (a instanceof Daw) {
					System.out.println(a.toString());
				}
			}
			break;
		default :
			System.out.println("Opción incorrecta");
			break;
		}
		
		//System.out.println(lista.toString());
		
		sc.close();
	}
	
	public static void cambiarAlumno(ArrayList<Alumno> lista){
		Scanner sc = new Scanner(System.in);
		String cad = "";
		System.out.print("Escribir el nombre del alumno a cambiar de curso: ");
		cad = sc.nextLine().toLowerCase();
		int pos = busquedaPosAlumno(lista, cad);
		Alumno aux;
		
		if(pos != -1) {
			aux = lista.get(pos);
			if (aux instanceof Daw) {
				DAM nuevoA = new DAM(aux);
				lista.remove(pos);
				lista.add(nuevoA);
			}
			else {
				Daw nuevoA = new Daw(aux);
				lista.remove(pos);
				lista.add(nuevoA);
			}
		}
		else {
			System.out.println("Error, no se ha encontrado el alumno");
		}
		sc.close();
	}
	
	public static int busquedaPosAlumno(ArrayList<Alumno> lista, String cad) {
		int pos = -1; 
		int cont = 0;
		
		for(Alumno a : lista) {
			if(a.nombreAlumno.equals(cad)) {
				pos = cont;
			}
			cont++;
		}
		
		return pos;  // si no ha encontrado la pos del alumno se devuelve -1
	}
}

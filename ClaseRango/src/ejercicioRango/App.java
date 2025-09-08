package ejercicioRango;

import java.util.Arrays;

public class App {
	public static void main(String[] args) {
		Rango []vectorRangos = {Rango.abierto(1, 2),
				Rango.abierto(2, 2),
				Rango.abierto(1, 3),
				Rango.abiertoIzquierda(1, 2),
				Rango.abierto(3, 10)};

		Rango.ordenarRangos(vectorRangos);
		
		//Arrays.sort(vectorRangos);
		
		for(int i = 0; i < vectorRangos.length; i++) {
			System.out.println(vectorRangos[i]);
		}
		
		System.out.println(Rango.rangoCompleto());
	}
}

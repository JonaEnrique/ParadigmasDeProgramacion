package ejercicioRangoTEST;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import ejercicioRango.Rango;

import java.util.Arrays;

class RangoTest {

	@Test
	void pruebaNumeroDentroDeRango() {
		Rango ran1 = Rango.abiertoIzquierda(1, 10);
		
		assertTrue(ran1.estaDentroDeRango(1.21));
	}
	
	@Test
	void pruebaRangoDentroDeRango() {
		Rango ran1 = Rango.abiertoIzquierda(1, 10);
		Rango ran2 = Rango.abiertoIzquierda(2,10);
		
		assertTrue(ran1.estaDentroDeRango(ran2));
	}
	
	@Test
	void pruebaNumeroFueraDeRango() {
		Rango ran1 = Rango.abiertoIzquierda(1, 10);
		
		assertFalse(ran1.estaDentroDeRango(1));
	}
	
	@Test
	void pruebaRangoFueraDeRango() {
		Rango ran1 = Rango.abiertoIzquierda(1, 10);
		Rango ran2 = Rango.abiertoIzquierda(1,10);
		
		assertFalse(ran1.estaDentroDeRango(ran2));
	}
	
	@Test
	void pruebaInterseccionRangos1() {
		Rango ran1 = Rango.abierto(2, 10); // (10, 10)
		Rango ran2 = Rango.abierto(2,10); // (2,10)
		
		assertTrue(ran1.hayInterseccion(ran2));
	}
	
	@Test
	void pruebaInterseccionRangos2() {
		Rango ran1 = Rango.abierto(2, 10); // (10, 10)
		Rango ran2 = Rango.abierto(3, 12); // (2,10)
		
		assertTrue(ran1.hayInterseccion(ran2));
	}
	
	@Test
	void pruebaRangoSonIguales() {
		Rango ran = Rango.abierto(1, 10);
		assertTrue(ran.esIgual(Rango.abierto(1, 10)));
	}
	
	@Test
	void pruebaOrdenarRangos() {
		Rango []vectorSinOrdenar = {
				Rango.abierto(3, 10),
				Rango.abierto(1, 2),
				Rango.abierto(1, 3),
				Rango.abiertoIzquierda(1, 2)
		};
		
		
		Rango []vectorOrdenado = {
				Rango.abierto(1, 2),
				Rango.abiertoIzquierda(1, 2),
				Rango.abierto(1, 3),
				Rango.abierto(3, 10)
		};
		
		Arrays.sort(vectorSinOrdenar);
		
		assertEquals(vectorSinOrdenar, vectorOrdenado);
	}
}

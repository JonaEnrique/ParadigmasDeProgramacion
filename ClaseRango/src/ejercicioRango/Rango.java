package ejercicioRango;

public class Rango implements Comparable<Rango> {
	private double inicio;
	private double fin;
	private boolean incluyeInicio;
	private boolean incluyeFin;

	private Rango(double inicio, double fin, boolean incluyeInicio, boolean incluyeFin) {
		if (inicio > fin) {
			throw new IllegalArgumentException("Inicio no puede ser mayor que fin.");
		}

		this.inicio = inicio;
		this.fin = fin;
		this.incluyeInicio = incluyeInicio;
		this.incluyeFin = incluyeFin;
	}

	/*
	 * Los métodos son estáticos para que se puedan llamar sin crear un objeto
	 * antes, y justamente porque el constructor privado no permite hacer new
	 * Rango(...).
	 */
	public static Rango cerrado(double inicio, double fin) {
		return new Rango(inicio, fin, true, true);
	}

	public static Rango abierto(double inicio, double fin) {
		return new Rango(inicio, fin, false, false);
	}

	public static Rango abiertoIzquierda(double inicio, double fin) {
		return new Rango(inicio, fin, false, true);
	}

	public static Rango abiertoDerecha(double inicio, double fin) {
		return new Rango(inicio, fin, true, false);
	}

	public boolean estaDentroDeRango(double num) {
		return (num > this.inicio || (num == this.inicio && this.incluyeInicio))
				&& (num < this.fin || (num == this.fin && this.incluyeFin));
	}

	public boolean estaDentroDeRango(Rango ran) {
		return ((ran.inicio > this.inicio || (ran.inicio == this.inicio && this.incluyeInicio))
				&& (ran.inicio < this.fin || (ran.inicio == this.fin && this.incluyeFin)))
				&& ((ran.fin > this.inicio || (ran.fin == this.inicio && this.incluyeInicio))
						&& (ran.fin < this.fin || (ran.fin == this.fin && this.incluyeFin)));
	}

	public boolean hayInterseccion(Rango ran) {
		/*
		 * Si el maximo inicio es mayor al menor fin -> significa que no se cruzan Si el
		 * maximo inicio es igual al menor fin y alguno de los dos no está includo ->
		 * significa que no se cruzan
		 */

		int cmpInicios = Double.compare(this.inicio, ran.inicio);
		double nuevoInicio;
		boolean nuevoIncluyeInicio;

		if (cmpInicios > 0) {
			nuevoInicio = this.inicio;
			nuevoIncluyeInicio = this.incluyeInicio;
		} else if (cmpInicios < 0) {
			nuevoInicio = ran.inicio;
			nuevoIncluyeInicio = ran.incluyeInicio;
		} else {
			nuevoInicio = this.inicio;
			nuevoIncluyeInicio = this.incluyeInicio && ran.incluyeInicio;
		}

		int cmpFines = Double.compare(this.fin, ran.fin);
		double nuevoFin;
		boolean nuevoIncluyeFin;

		if (cmpFines > 0) {
			nuevoFin = this.fin;
			nuevoIncluyeFin = this.incluyeFin;
		} else if (cmpFines < 0) {
			nuevoFin = ran.fin;
			nuevoIncluyeFin = ran.incluyeFin;
		} else {
			nuevoFin = this.fin;
			nuevoIncluyeFin = this.incluyeFin && ran.incluyeFin;
		}

		/*
		 * if(nuevoInicio > nuevoFin || (nuevoInicio == nuevoFin && !(nuevoIncluyeInicio
		 * && nuevoIncluyeFin))) { return false; } return true;
		 */

		return (nuevoInicio < nuevoFin) || (nuevoInicio == nuevoFin && (nuevoIncluyeInicio && nuevoIncluyeFin));
	}

	/*
	 * 
	 * public static boolean hayInterseccion(Rango ran1, Rango ran2) { return
	 * ran1.estaDentroDeRango(ran2.inicio) || ran1.estaDentroDeRango(ran2.fin); }
	 */

	public boolean esIgual(Rango rangoAComparar) {
		return this.inicio == rangoAComparar.inicio && this.fin == rangoAComparar.fin
				&& this.incluyeInicio == rangoAComparar.incluyeInicio && this.incluyeFin == rangoAComparar.incluyeFin;
	}

	private int compararRango(Rango rangoAComparar) {

		int cmpInicio = Double.compare(this.inicio, rangoAComparar.inicio);
		int cmpFin = Double.compare(this.fin, rangoAComparar.fin);

		if (cmpInicio == 0) {
			if (cmpFin == 0) {
				if (this.incluyeInicio == rangoAComparar.incluyeInicio) {
					if (this.incluyeFin == rangoAComparar.incluyeFin) {
						return this.incluyeFin ? 1 : -1;
					}
				} else {
					return this.incluyeInicio ? 1 : -1;
				}
			} else {
				return cmpFin;
			}
		}

		return cmpInicio;
	}
	
	public static Rango[] ordenarRangos(Rango [] vectorDeRangos) {
		Rango ranAux;
		int i = 0;
		boolean huboIntercambio = true;
		
		while(i < vectorDeRangos.length - 1 && huboIntercambio) {
			huboIntercambio = false;
			
			for(int j = 0; j < vectorDeRangos.length - 1 - i; j++) {
				if(vectorDeRangos[j].compararRango(vectorDeRangos[j + 1]) > 0) {
					ranAux = vectorDeRangos[j];
					
					vectorDeRangos[j] = vectorDeRangos[j + 1];
					vectorDeRangos[j + 1] = ranAux;
					
					huboIntercambio = true;
				}
			}
			i++;
		}
		
		
		return vectorDeRangos;
	}
	
	public static Rango rangoCompleto() {
        return new Rango(Double.MIN_VALUE, Double.MAX_VALUE, true, true);
    }
	
	@Override
	public String toString() {
		return (this.incluyeInicio ? "[" : "(") + this.inicio + ", " + this.fin + (this.incluyeFin ? "]" : ")");
	}

	@Override
	public int compareTo(Rango o) {
		int cmpInicio = Double.compare(this.inicio, o.inicio);
		int cmpFin = Double.compare(this.fin, o.fin);

		if (cmpInicio == 0) {
			if (cmpFin == 0) {
				if (this.incluyeInicio == o.incluyeInicio) {
					if (this.incluyeFin == o.incluyeFin) {
						return this.incluyeFin ? 1 : -1;
					}
				} else {
					return this.incluyeInicio ? 1 : -1;
				}
			} else {
				return cmpFin;
			}
		}

		return cmpInicio;
	}
}

package examen;

public class SalaTeatro {

	static final int FILAS = 6;
	static final int COLUMNAS = 10;
	static final char LIBRE = 'L';
	static final char RESERVADO = 'R';
	static final char OCUPADO = 'O';

	static void inicializar(char[][] sala) {
		for (int fila = 0; fila < FILAS; fila++) {
			for (int col = 0; col < COLUMNAS; col++) {
				sala[fila][col] = LIBRE;
			}
		}
	}

	static void pintarSala(char[][] sala) {
		System.out.println("   1  2  3  4  5  6  7  8  9  10");
		for (int fila = 0; fila < FILAS; fila++) {
			System.out.print((fila + 1) + " ");
			for (int col = 0; col < COLUMNAS; col++) {
				System.out.print(" " + sala[fila][col] + " ");
			}
			System.out.println();
		}
	}

	static boolean esPosicionValida(char[][] sala, int fila, int col) {
		return fila >= 0 && fila < FILAS && col >= 0 && col < COLUMNAS;
	}

	static int contarEstado(char[][] sala, char estado) {
		int total = 0;
		for (int fila = 0; fila < FILAS; fila++) {
			for (int col = 0; col < COLUMNAS; col++) {
				if (sala[fila][col] == estado)
					total++;
			}
		}
		return total;
	}

	static boolean reservarAsiento(char[][] sala, int fila, int col) {
		boolean posicionLibre = esPosicionValida(sala, fila, col) && sala[fila][col] == LIBRE;
		if (posicionLibre)
			sala[fila][col] = RESERVADO;
		return posicionLibre;
	}

	static int[] reservarGrupoEnFila(char[][] sala, int fila, int personas) {
		int inicio = -1;
		int contador = 0;
		int[] resultado = null;
		for (int col = 0; col < COLUMNAS && resultado == null; col++) {
			if (sala[fila][col] == LIBRE) {
				if (inicio == -1)
					inicio = col;
				contador++;
				if (contador == personas) {
					for (int k = inicio; k <= col; k++)
						sala[fila][k] = RESERVADO;
					resultado = new int[] { inicio, col };
				}
			} else {
				inicio = -1;
				contador = 0;
			}
		}
		return resultado;
	}

	static void confirmarReservas(char[][] sala) {
		for (int fila = 0; fila < FILAS; fila++) {
			for (int col = 0; col < COLUMNAS; col++) {
				if (sala[fila][col] == RESERVADO)
					sala[fila][col] = OCUPADO;
			}
		}
	}

	static void cancelarReservas(char[][] sala) {
		for (int fila = 0; fila < FILAS; fila++) {
			for (int col = 0; col < COLUMNAS; col++) {
				if (sala[fila][col] == RESERVADO)
					sala[fila][col] = LIBRE;
			}
		}
	}

	static void mostrarEstadisticas(char[][] sala) {
		int libres = contarEstado(sala, LIBRE);
		int reservados = contarEstado(sala, RESERVADO);
		int ocupados = contarEstado(sala, OCUPADO);
		int porcentaje = (ocupados * 100) / (FILAS * COLUMNAS);

		int filaMax = 0;
		int maxOcupados = 0;
		for (int fila = 0; fila < FILAS; fila++) {
			int ocupadosFila = 0;
			for (int col = 0; col < COLUMNAS; col++) {
				if (sala[fila][col] == OCUPADO)
					ocupadosFila++;
			}
			if (ocupadosFila > maxOcupados) {
				maxOcupados = ocupadosFila;
				filaMax = fila;
			}
		}

		System.out.println("Libres: " + libres);
		System.out.println("Reservados: " + reservados);
		System.out.println("Ocupados: " + ocupados);
		System.out.println("Ocupacion real: " + porcentaje + "%");
		System.out.println("Fila con mas ocupados: " + (filaMax + 1));
	}
}
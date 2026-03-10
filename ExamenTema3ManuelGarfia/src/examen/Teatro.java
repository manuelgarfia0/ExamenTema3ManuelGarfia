package examen;

import java.util.Scanner;

public class Teatro {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		char[][] sala = new char[SalaTeatro.FILAS][SalaTeatro.COLUMNAS];
		SalaTeatro.inicializar(sala);

		int opcion = 0;
		while (opcion != 7) {
			System.out.println("--- TEATRO ---");
			System.out.println("1. Mostrar sala");
			System.out.println("2. Reservar asiento suelto");
			System.out.println("3. Reservar grupo en fila");
			System.out.println("4. Confirmar reservas (R -> O)");
			System.out.println("5. Cancelar reservas (R -> L)");
			System.out.println("6. Estadisticas");
			System.out.println("7. Salir");
			System.out.print("Opcion: ");

			while (!scanner.hasNextInt()) {
				scanner.next();
				System.out.print("Introduce un numero: ");
			}
			opcion = scanner.nextInt();
			scanner.nextLine();

			if (opcion == 1) {
				SalaTeatro.pintarSala(sala);

			} else if (opcion == 2) {
				System.out.print("Introduce la fila: ");
				while (!scanner.hasNextInt()) {
					scanner.next();
					System.out.print("Introduce un numero: ");
				}
				int fila = scanner.nextInt() - 1;
				scanner.nextLine();

				System.out.print("Introduce la columna: ");
				while (!scanner.hasNextInt()) {
					scanner.next();
					System.out.print("Introduce un numero: ");
				}
				int col = scanner.nextInt() - 1;
				scanner.nextLine();

				boolean reservado = SalaTeatro.reservarAsiento(sala, fila, col);
				if (reservado) {
					System.out.println("Asiento reservado.");
				} else {
					System.out.println("No se pudo reservar. Posicion invalida o asiento no libre.");
				}

			} else if (opcion == 3) {
				System.out.print("Introduce la fila: ");
				while (!scanner.hasNextInt()) {
					scanner.next();
					System.out.print("Introduce un numero: ");
				}
				int fila = scanner.nextInt() - 1;
				scanner.nextLine();

				System.out.print("Numero de personas: ");
				while (!scanner.hasNextInt()) {
					scanner.next();
					System.out.print("Introduce un numero: ");
				}
				int personas = scanner.nextInt();
				scanner.nextLine();

				boolean rangoValido = SalaTeatro.esPosicionValida(sala, fila, 0) && personas >= 1
						&& personas <= SalaTeatro.COLUMNAS;
				if (!rangoValido) {
					System.out.println("Valores fuera de rango.");
				} else {
					int[] bloque = SalaTeatro.reservarGrupoEnFila(sala, fila, personas);
					if (bloque != null) {
						System.out.println("Grupo reservado en fila " + (fila + 1) + ", columnas " + (bloque[0] + 1)
								+ " a " + (bloque[1] + 1));
					} else {
						System.out.println("No hay " + personas + " asientos consecutivos libres en esa fila.");
					}
				}

			} else if (opcion == 4) {
				SalaTeatro.confirmarReservas(sala);
				System.out.println("Reservas confirmadas.");

			} else if (opcion == 5) {
				SalaTeatro.cancelarReservas(sala);
				System.out.println("Reservas canceladas.");

			} else if (opcion == 6) {
				SalaTeatro.mostrarEstadisticas(sala);

			} else if (opcion == 7) {
				System.out.println("Hasta pronto.");

			} else {
				System.out.println("Opcion no valida.");
			}
		}

		scanner.close();
	}
}
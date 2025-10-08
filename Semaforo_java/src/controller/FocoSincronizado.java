package controller;

public class FocoSincronizado implements Foco {
	private boolean disponible = true;
	private int estado = 0; // 0:rojo, 1:verde, 2:amarillo
	private String semaforoActual = "";

	public synchronized void devolver() {
		estado = 2;
		notifyAll();

		try {
			Thread.sleep(100);
		} catch (InterruptedException ex) {
		}

		estado = 0; // Cambiar a rojo
		disponible = true;
		notifyAll();
	}

	public synchronized void obtener() {
		while (!disponible) {
			try {
				wait();
			} catch (InterruptedException ex) {
			}
		}
		estado = 1; // Verde
		disponible = false;
		semaforoActual = Thread.currentThread().getName();
	}

	public synchronized boolean esAmarillo() {
		return estado == 2;
	}

	public synchronized boolean esVerde() {
		return estado == 1;
	}

	public synchronized boolean esRojo() {
		return estado == 0;
	}

}
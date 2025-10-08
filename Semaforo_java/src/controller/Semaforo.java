package controller;

import java.awt.Rectangle;
import java.util.Random;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.ImageIcon;

public class Semaforo extends Thread {
	private JLabel carro, semaforoRojo, semaforoAmarillo, semaforoVerde;

	private int op;
	private Foco foco;
	private String rutaAmarillo;

	// Velocidades

	private static final int VELOCIDAD_NORMAL = 20;
	private static final int VELOCIDAD_ACELERACION = 30;

	// Definición precisa de la intersección (450-850 x, 150-485 y)

	private static final Rectangle INTERSECCION = new Rectangle(450, 150, 400, 335);

	// Pasos peatonales

	private static final Rectangle PASO_PEATONAL_VERTICAL = new Rectangle(450, INTERSECCION.y + INTERSECCION.height,
			400, 75);
	private static final Rectangle PASO_PEATONAL_HORIZONTAL = new Rectangle(INTERSECCION.x - 75, 500, 75, 335);

	// Límites de la pantalla
	private static final int LIMITE_VERTICAL = 800;
	private static final int LIMITE_HORIZONTAL = 1200;

	private boolean detenerCarro = false;
	private boolean estaEnRojo = false;
	private boolean estaEnAmarillo = false;

	public Semaforo(JLabel carro, JLabel semaforoRojo, JLabel semaforoVerde,
			Foco foco, JLabel fondoInicio, JButton botonInicio, int op, String nombre) {

		super(nombre);
		this.carro = carro;
		this.semaforoRojo = semaforoRojo;
		this.semaforoVerde = semaforoVerde;
		this.foco = foco;
		this.op = op;

		// Semaforo amarillo

		this.rutaAmarillo = "img/semaforos/amarillo/semaforo"
				+ op + ".png";

		this.semaforoAmarillo = new JLabel(new ImageIcon(rutaAmarillo));
		this.semaforoAmarillo.setBounds(semaforoRojo.getBounds());
		this.semaforoAmarillo.setVisible(false);
		carro.getParent().add(semaforoAmarillo, 0);
	}

	public void run() {
		try {
			while (true) {
				foco.obtener();
				detenerCarro = false;
				estaEnRojo = false;
				estaEnAmarillo = false;

				// Fase VERDE
				semaforoRojo.setVisible(false);
				semaforoAmarillo.setVisible(false);
				semaforoVerde.setVisible(true);
				System.out.println(getName() + " VERDE");
				moverCarro(3400);

				// Fase AMARILLO
				semaforoVerde.setVisible(false);
				semaforoAmarillo.setVisible(true);
				estaEnAmarillo = true;
				System.out.println(getName() + " AMARILLO");
				moverCarro(2220);
				estaEnAmarillo = false;

				// Fase ROJO
				semaforoAmarillo.setVisible(false);
				semaforoRojo.setVisible(true);
				estaEnRojo = true;
				System.out.println(getName() + " ROJO");
				estaEnRojo = false;

				foco.devolver();
				Thread.sleep(100); // Espera antes de nuevo ciclo
			}
		} catch (InterruptedException ex) {
			ex.printStackTrace();
		}
	}

	private void moverCarro(int tiempoMS) throws InterruptedException {
		long inicio = System.currentTimeMillis();
		long fin = inicio + tiempoMS;

		while (System.currentTimeMillis() < fin) {
			Rectangle posicion = carro.getBounds();
			boolean antesDeInterseccion = false;
			boolean enInterseccion = false;
			boolean despuesDeInterseccion = false;
			boolean antesDePasoPeatonal = false;
			boolean enPasoPeatonal = false;

			// Determinar posición relativa

			if (op == 1) { // Vertical (hacia arriba)

				// Verificar si está antes del paso peatonal (más abajo que el paso peatonal)
				antesDePasoPeatonal = posicion.y > PASO_PEATONAL_VERTICAL.y + PASO_PEATONAL_VERTICAL.height;

				// Verificar si está en el paso peatonal
				enPasoPeatonal = posicion.y <= PASO_PEATONAL_VERTICAL.y + PASO_PEATONAL_VERTICAL.height &&
						posicion.y + posicion.height >= PASO_PEATONAL_VERTICAL.y;

				// Verificar posición respecto a la intersección
				antesDeInterseccion = posicion.y > INTERSECCION.y + INTERSECCION.height;
				enInterseccion = posicion.y <= INTERSECCION.y + INTERSECCION.height &&
						posicion.y + posicion.height >= INTERSECCION.y;
				despuesDeInterseccion = posicion.y + posicion.height < INTERSECCION.y;

			} else if (op == 2) { // Horizontal (hacia la derecha)

				// Verificar si está antes del paso peatonal (más a la izquierda)
				antesDePasoPeatonal = posicion.x + posicion.width < PASO_PEATONAL_HORIZONTAL.x;

				// Verificar si está en el paso peatonal
				enPasoPeatonal = posicion.x + posicion.width >= PASO_PEATONAL_HORIZONTAL.x &&
						posicion.x <= PASO_PEATONAL_HORIZONTAL.x + PASO_PEATONAL_HORIZONTAL.width;

				// Verificar posición respecto a la intersección
				antesDeInterseccion = posicion.x + posicion.width < INTERSECCION.x;
				enInterseccion = posicion.x + posicion.width >= INTERSECCION.x &&
						posicion.x <= INTERSECCION.x + INTERSECCION.width;
				despuesDeInterseccion = posicion.x > INTERSECCION.x + INTERSECCION.width;
			}

			// Lógica de movimiento según el color del semáforo
			if (estaEnRojo) {
				if (despuesDeInterseccion) {
					// Si ya pasó la intersección, sigue avanzando normalmente
					detenerCarro = false;
					moverConVelocidad(VELOCIDAD_NORMAL);
				} else if (enInterseccion) {
					// Si está en la intersección cuando la luz se pone roja, debe salir rápidamente
					detenerCarro = false;
					moverConVelocidad(VELOCIDAD_ACELERACION);
				} else if (antesDePasoPeatonal && antesDeInterseccion) {
					// Si está antes de la intersección (y por lo tanto antes del paso peatonal),
					// avanza hasta la intersección y se detiene al llegar
					detenerCarro = false;
					avanzarHastaPasoPeatonal();
				} else {
					// En cualquier otro caso (por seguridad), se detiene
					detenerCarro = true;
				}
			} else if (estaEnAmarillo) {
				if (despuesDeInterseccion) {
					// Si ya pasó la intersección, sigue avanzando normalmente
					detenerCarro = false;
					moverConVelocidad(VELOCIDAD_NORMAL);
				} else if (enInterseccion) {
					// Si está dentro de la intersección con luz amarilla, debe salir rápidamente
					detenerCarro = false;
					moverConVelocidad(VELOCIDAD_ACELERACION);
				} else if (antesDeInterseccion) {
					// Si está antes de la intersección, avanza hasta ella pero se detiene al llegar
					detenerCarro = false;
					avanzarHastaPasoPeatonal();
				} else {
					// En cualquier otro caso (por seguridad), se detiene
					detenerCarro = true;
				}
			} else {
				// Luz verde, avanza libremente
				detenerCarro = false;
				moverConVelocidad(VELOCIDAD_NORMAL);
			}

			// Verificar si el carro necesita reiniciarse
			verificarReinicio();

			Thread.sleep(50); // Pausa para la animación

		}
	}

	private void avanzarHastaPasoPeatonal() {
		Rectangle posicion = carro.getBounds();

		if (op == 1) { // Vertical (hacia arriba)
			// Para movimiento vertical, el carro debe detenerse justo en el borde inferior
			// del paso peatonal
			int distanciaAlPaso = posicion.y - (PASO_PEATONAL_VERTICAL.y + PASO_PEATONAL_VERTICAL.height);

			if (distanciaAlPaso <= VELOCIDAD_NORMAL && distanciaAlPaso > 0) {
				// Si está a menos de un movimiento del paso peatonal pero no ha llegado,
				// lo posicionamos exactamente en el borde del paso
				posicion.y = PASO_PEATONAL_VERTICAL.y + PASO_PEATONAL_VERTICAL.height + 1;
				carro.setBounds(posicion);
				detenerCarro = true;
			} else if (distanciaAlPaso <= 0 && posicion.y + posicion.height > PASO_PEATONAL_VERTICAL.y) {
				// Si ya está parcialmente en el paso peatonal, se detiene inmediatamente
				detenerCarro = true;
			} else if (distanciaAlPaso > VELOCIDAD_NORMAL) {
				// Si está lejos, avanza normal
				moverConVelocidad(VELOCIDAD_NORMAL);
			}
		} else if (op == 2) { // Horizontal (hacia la derecha)
			// Para movimiento horizontal, calculamos la distancia al borde del paso
			// peatonal
			int distanciaAlPaso = PASO_PEATONAL_HORIZONTAL.x - (posicion.x + posicion.width);

			if (distanciaAlPaso <= VELOCIDAD_NORMAL && distanciaAlPaso > 0) {
				// Si está a menos de un movimiento del paso peatonal pero no ha llegado,
				// lo posicionamos exactamente en el borde del paso
				posicion.x = PASO_PEATONAL_HORIZONTAL.x - posicion.width - 1;
				carro.setBounds(posicion);
				detenerCarro = true;
			} else if (distanciaAlPaso <= 0
					&& posicion.x < PASO_PEATONAL_HORIZONTAL.x + PASO_PEATONAL_HORIZONTAL.width) {
				// Si ya está parcialmente en el paso peatonal, se detiene inmediatamente
				detenerCarro = true;
			} else if (distanciaAlPaso > VELOCIDAD_NORMAL) {
				// Si está lejos, avanza normal
				moverConVelocidad(VELOCIDAD_NORMAL);
			}
		}
	}

	private void moverConVelocidad(int velocidad) {
		if (detenerCarro)
			return;

		Rectangle posicion = carro.getBounds();
		Random random = new Random();
		int movimiento = random.nextInt(velocidad / 2) + velocidad / 2;

		if (op == 1) { // Vertical (hacia arriba)
			posicion.y -= movimiento;
		} else if (op == 2) { // Horizontal (hacia la derecha)
			posicion.x += movimiento;
		}

		carro.setBounds(posicion);
	}

	private void verificarReinicio() {
		Rectangle posicion = carro.getBounds();
		boolean reiniciado = false;

		if (op == 1) { // Vertical
			if (posicion.y + posicion.height <= 0) {
				posicion.y = LIMITE_VERTICAL;
				reiniciado = true;
			}
		} else if (op == 2) { // Horizontal
			if (posicion.x >= LIMITE_HORIZONTAL) {
				posicion.x = 0 - posicion.width;
				reiniciado = true;
			}
		}

		if (reiniciado) {
			// Resetear estados al reiniciar
			detenerCarro = false;
			estaEnRojo = false; // También resetear el estado del semáforo para este carro
			estaEnAmarillo = false;
			carro.setBounds(posicion);
		}
	}
}
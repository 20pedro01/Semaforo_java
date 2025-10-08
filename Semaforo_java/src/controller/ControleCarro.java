package controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JLabel;

public class ControleCarro implements ActionListener {
	private JLabel carro1, carro2;
	private JLabel semaforoRojo1, semaforoRojo2;
	private JLabel semaforoVerde1, semaforoVerde2;
	private JLabel fondoInicio;
	private JButton botonInicio;

	private Foco foco = new FocoSincronizado();

	public ControleCarro(JLabel carro1, JLabel carro2,
			JLabel semaforoRojo1,
			JLabel semaforoRojo2,
			JLabel semaforoVerde1, JLabel semaforoVerde2,
			JLabel fondoInicio, JButton botonInicio) {

		this.carro1 = carro1;
		this.carro2 = carro2;
		this.semaforoRojo1 = semaforoRojo1;
		this.semaforoRojo2 = semaforoRojo2;
		this.semaforoVerde1 = semaforoVerde1;
		this.semaforoVerde2 = semaforoVerde2;
		this.fondoInicio = fondoInicio;
		this.botonInicio = botonInicio;
	}

	public void actionPerformed(ActionEvent e) {
		fondoInicio.setVisible(false);
		botonInicio.setVisible(false);

		Semaforo ts1 = new Semaforo(carro1, semaforoRojo1, semaforoVerde1,
				foco, fondoInicio, botonInicio, 1, "Semaforo 1");

		Semaforo ts2 = new Semaforo(carro2, semaforoRojo2, semaforoVerde2,
				foco, fondoInicio, botonInicio, 2, "Semaforo 2");

		ts1.start();
		ts2.start();
	}
}

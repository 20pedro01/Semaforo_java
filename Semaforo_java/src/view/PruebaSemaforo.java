package view;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.Image;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import controller.ControleCarro;

public class PruebaSemaforo extends JFrame {
	private static final long serialVersionUID = 1L;
	private JPanel painel;

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					PruebaSemaforo frame = new PruebaSemaforo();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public PruebaSemaforo() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setExtendedState(JFrame.MAXIMIZED_BOTH);
		setResizable(false);

		painel = new JPanel();

		setContentPane(painel);

		painel.setLayout(null);

		// Fondo de inicio

		JLabel fondoInicio = new JLabel();
		fondoInicio.setBounds(0, 0, getWidth(), getHeight());

		ImageIcon imageIcon = new ImageIcon(
				"/img/fondo_inicio.png");

		addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				ajustarImagen(fondoInicio);
			}
		});

		painel.add(fondoInicio);

		// Boton de inicio

		JButton botonInicio = new JButton();
		botonInicio.setBounds(450, 450, 410, 67);
		botonInicio.setBackground(Color.white);

		JLabel nombreBoton = new JLabel();
		nombreBoton.setIcon(new ImageIcon(
				"/img/iniciar.png"));
		botonInicio.add(nombreBoton);
		painel.add(botonInicio);

		// Semaforos rojo

		JLabel semaforoRojo1 = new JLabel();
		semaforoRojo1.setIcon(new ImageIcon(
				"img/semaforos/rojo/semaforo1.png"));
		semaforoRojo1.setBounds(720, 150, 128, 43);

		painel.add(semaforoRojo1);

		JLabel semaforoRojo2 = new JLabel();
		semaforoRojo2.setIcon(new ImageIcon(
				"img/semaforos/rojo/semaforo2.png"));
		semaforoRojo2.setBounds(850, 360, 43, 128);

		painel.add(semaforoRojo2);

		// Semaforos verde

		JLabel semaforoVerde1 = new JLabel();
		semaforoVerde1.setIcon(new ImageIcon(
				"img/semaforos/verde/semaforo1.png"));
		semaforoVerde1.setBounds(720, 150, 128, 43);

		semaforoVerde1.setVisible(false);
		painel.add(semaforoVerde1);

		JLabel semaforoVerde2 = new JLabel();
		semaforoVerde2.setIcon(new ImageIcon(
				"img/semaforos/verde/semaforo2.png"));
		semaforoVerde2.setBounds(850, 360, 43, 128);

		semaforoVerde2.setVisible(false);
		painel.add(semaforoVerde2);

		// Fondo
		JLabel fondo = new JLabel();
		fondo.setBounds(0, 0, getWidth(), getHeight());

		ImageIcon fondoimageIcon = new ImageIcon(
				"/img/fondo.png");
		addComponentListener(new ComponentAdapter() {
			@Override
			public void componentResized(ComponentEvent e) {
				ajustarImagen1(fondo);
			}
		});

		painel.add(fondo);

		// Carros

		JLabel carro1 = new JLabel();
		carro1.setIcon(new ImageIcon(
				"img/carros/carro1.png"));
		carro1.setBounds(700, 550, 64, 115);

		painel.add(carro1);

		JLabel carro2 = new JLabel();
		carro2.setIcon(new ImageIcon(
				"img/carros/carro2.png"));
		carro2.setBounds(350, 381, 115, 64);

		painel.add(carro2);

		painel.add(fondo);

		ControleCarro cc = new ControleCarro(carro1, carro2, semaforoRojo1, semaforoRojo2, semaforoVerde1,
				semaforoVerde2,
				fondoInicio, botonInicio);

		botonInicio.addActionListener(cc);

	}

	private void ajustarImagen(JLabel fondoInicio) {
		int width = getWidth();
		int height = getHeight();

		// Redimensionar la imagen
		ImageIcon imageIcon = new ImageIcon(
				"/img/fondo_inicio.png");
		Image img = imageIcon.getImage();
		Image resizedImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
		fondoInicio.setIcon(new ImageIcon(resizedImg));
		fondoInicio.setBounds(0, 0, width, height);
	}

	private void ajustarImagen1(JLabel fondo) {
		int width = getWidth();
		int height = getHeight();
		ImageIcon imageIcon = new ImageIcon(
				"/img/fondo.png");
		Image img = imageIcon.getImage();
		Image resizedImg = img.getScaledInstance(width, height, Image.SCALE_SMOOTH);
		fondo.setIcon(new ImageIcon(resizedImg));
		fondo.setBounds(0, 0, width, height);
	}
}
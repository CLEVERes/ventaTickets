package es.studium;

import java.awt.Button;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;

/**
 * Clase que genera la vista detallada para el primer evento.
 * Muestra información específica como nombre, descripción, fecha, horario y ubicación.
 * * @author Klebert Rodriguez, Yedra de la Fuente
 */
public class VistaInformacionEvento1
{
	public Frame ventana = new Frame("Detalles Evento 1");
	private Label lblTitulo = new Label("DETALLES DEL EVENTO", Label.CENTER);
	
	public Label lblNombre = new Label("");
	public Label lblDescripcion = new Label("");
	public Label lblFecha = new Label("");
	public Label lblHorario = new Label("");
	public Label lblUbicacion = new Label("");
	
	public Button btnVolver = new Button("Volver al Panel");

	private Color fondoOscuro = new Color(30, 32, 38);
	private Color textoBlanco = new Color(240, 240, 240);
	private Color textoGris = new Color(180, 185, 190);
	private Color grisBoton = new Color(90, 95, 100);

	/**
	 * Constructor que configura la disposición, fuentes y colores de la ventana de información del evento 1.
	 */
	public VistaInformacionEvento1()
	{
		ventana.setLayout(new GridLayout(7, 1, 0, 15));
		ventana.setBackground(fondoOscuro);
		
		lblTitulo.setFont(new Font("Arial", Font.BOLD, 18));
		lblTitulo.setForeground(textoBlanco);
		ventana.add(lblTitulo);
		
		Font fDatos = new Font("Arial", Font.PLAIN, 14);
		Label[] labels = {lblNombre, lblDescripcion, lblFecha, lblHorario, lblUbicacion};
		
		for (Label lbl : labels) {
			lbl.setFont(fDatos);
			lbl.setForeground(textoGris);
			lbl.setAlignment(Label.CENTER); 
			ventana.add(lbl);
		}
		
		btnVolver.setBackground(grisBoton);
		btnVolver.setForeground(Color.WHITE);
		btnVolver.setFont(new Font("Arial", Font.BOLD, 12));
		ventana.add(btnVolver);

		ventana.setSize(400, 400);
		ventana.setResizable(false);		
		ventana.setLocationRelativeTo(null);
		ventana.setVisible(true);
	}
}
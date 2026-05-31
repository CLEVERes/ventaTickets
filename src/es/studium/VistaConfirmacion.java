package es.studium;

import java.awt.*;

/**
 * Esta clase genera la vista del resumen de los datos suministrados
 * 
 * @author Klebert Rodriguez, Yedra de la Fuente
 */

public class VistaConfirmacion
{
	public Frame ventana = new Frame("Resumen de Compra");
	
	// Títulos de sección
	public Label lblComprador = new Label("--- DATOS DEL COMPRADOR ---", Label.CENTER);
	public Label lblResumen = new Label("--- DETALLES DEL EVENTO ---", Label.CENTER);
	
	// Datos del comprador
	public Label lblNombre = new Label("", Label.CENTER);
	public Label lblEmail = new Label("", Label.CENTER);
	public Label lblTelefono = new Label("", Label.CENTER);
	
	// Datos del evento
	public Label lblEvento = new Label("", Label.CENTER);
	public Label lblFecha = new Label("", Label.CENTER);
	public Label lblHorario = new Label("", Label.CENTER);
	public Label lblUbicacion = new Label("", Label.CENTER);
	
	// Desglose de precios
	public Label lblCategoria = new Label("", Label.CENTER);
	public Label lblPrecio = new Label("", Label.CENTER);
	public Label lblCantidad = new Label("", Label.CENTER);
	public Label lblPrecioTotal = new Label("", Label.CENTER);
	
	public Button btnPago = new Button("Confirmar y Pagar");
	public Button btnCancelar = new Button("Cancelar");
	
	public Dialog dlg = new Dialog(ventana, "Selección", true);
	public Label lblDlg = new Label("", Label.CENTER);
	
	// Colores bonitos y modernos
	private Color fondoOscuro = new Color(30, 32, 38);
	private Color textoBlanco = new Color(240, 240, 240);

	// Colores
	Color fondo = new Color(30, 32, 38);
	Color neonVerde = new Color(0, 255, 150);
	Color blanco = Color.WHITE;

	
	/**
	 * Constructor que configura el diseño, estilos y componentes de la ventana de confirmación.
	 */
	public VistaConfirmacion()
	{
		// 15 filas para que todo esté bien espaciado
		ventana.setLayout(new GridLayout(15, 1, 0, 2));
		ventana.setBackground(fondo);
		
		Font fuenteTitulo = new Font("Arial", Font.BOLD, 14);
		Font fuenteDato = new Font("Arial", Font.PLAIN, 12);

		// --- SECCIÓN COMPRADOR ---
		lblComprador.setForeground(neonVerde);
		lblComprador.setFont(fuenteTitulo);
		ventana.add(lblComprador);

		lblNombre.setForeground(blanco);
		lblNombre.setFont(fuenteDato);
		ventana.add(lblNombre);

		lblEmail.setForeground(blanco);
		lblEmail.setFont(fuenteDato);
		ventana.add(lblEmail);

		lblTelefono.setForeground(blanco);
		lblTelefono.setFont(fuenteDato);
		ventana.add(lblTelefono);

		// Espacio de separación
		ventana.add(new Label(""));

		// --- SECCIÓN EVENTO ---
		lblResumen.setForeground(neonVerde);
		lblResumen.setFont(fuenteTitulo);
		ventana.add(lblResumen);

		lblEvento.setForeground(blanco);
		lblEvento.setFont(fuenteDato);
		ventana.add(lblEvento);

		lblFecha.setForeground(blanco);
		lblFecha.setFont(fuenteDato);
		ventana.add(lblFecha);

		lblHorario.setForeground(blanco);
		lblHorario.setFont(fuenteDato);
		ventana.add(lblHorario);

		lblUbicacion.setForeground(blanco);
		lblUbicacion.setFont(fuenteDato);
		ventana.add(lblUbicacion);

		lblCategoria.setForeground(blanco);
		lblCategoria.setFont(fuenteDato);
		ventana.add(lblCategoria);

		lblPrecio.setForeground(blanco);
		lblPrecio.setFont(fuenteDato);
		ventana.add(lblPrecio);

		lblCantidad.setForeground(blanco);
		lblCantidad.setFont(fuenteDato);
		ventana.add(lblCantidad);

		// --- PRECIO FINAL DESTACADO ---
		lblPrecioTotal.setFont(new Font("Arial", Font.BOLD, 18));
		lblPrecioTotal.setForeground(neonVerde);
		ventana.add(lblPrecioTotal);

		// --- BOTONES ---
		Panel panelBotones = new Panel(new FlowLayout());
		panelBotones.setBackground(fondo);
		
		btnPago.setBackground(neonVerde);
		btnPago.setForeground(Color.BLACK);
		btnPago.setFont(new Font("Arial", Font.BOLD, 13));
		
		btnCancelar.setBackground(new Color(255, 80, 80)); // Rojo
		btnCancelar.setForeground(blanco);
		
		panelBotones.add(btnPago);
		panelBotones.add(btnCancelar);
		ventana.add(panelBotones);

		// Ajustes finales
		ventana.setSize(450, 650);
		ventana.setResizable(false);		
		ventana.setLocationRelativeTo(null);
		ventana.setVisible(false);
		
		dlg.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
		dlg.setBackground(fondoOscuro);
		
		lblDlg.setForeground(textoBlanco);
		lblDlg.setFont(new Font("Arial", Font.BOLD, 14));
		
		dlg.add(lblDlg);
		
		dlg.setSize(800, 150);
		dlg.setResizable(false);		
		dlg.setLocationRelativeTo(ventana);
	}
}
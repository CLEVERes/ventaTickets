package es.studium;

import java.awt.*;

public class VistaTicket
{
	public Frame ventana = new Frame("Compra de Entradas");
	
	// --- COMPONENTES DECLARADOS ANTES DEL CONSTRUCTOR ---
	public Label lblEvento = new Label(" SELECCIONAR EVENTO:");
	public Choice choiceEvento = new Choice();
	
	public Label lblNombre = new Label(" NOMBRE:");
	public TextField txtNombre = new TextField(15);
	
	public Label lblEmail = new Label(" EMAIL:");
	public TextField txtEmail = new TextField(15);
	
	public Label lblTelefono = new Label(" TELEFONO:");
	public TextField txtTelefono = new TextField(15);
	
	public Label lblCantidad = new Label(" TICKETS:");
	public Choice choiceCantidad = new Choice();
	
	public Label lblCategoria = new Label(" CATEGORÍA:");
	public Choice choiceCategoria = new Choice();
	
	public Label lblPrecioTotal = new Label("Precio Total: 0.00 €", Label.CENTER);
	public Button btnContinuar = new Button("CONTINUAR");

	// Colores
	Color fondo = new Color(30, 32, 38);
	Color neon = new Color(0, 255, 150);
	Color gris = new Color(180, 185, 190);

	public VistaTicket()
	{
		ventana.setLayout(new GridLayout(9, 2, 10, 15));
		ventana.setBackground(fondo);
		Font fuenteLabel = new Font("Arial", Font.BOLD, 11);

		// --- CONFIGURACIÓN Y ESTILO ---
		
		// Agrupamos los labels en un array para aplicarles el estilo rápido
		Label[] etiquetas = {lblEvento, lblNombre, lblEmail, lblTelefono, lblCantidad, lblCategoria};
		for (Label l : etiquetas) {
			l.setForeground(gris);
			l.setFont(fuenteLabel);
		}

		// Rellenar cantidad
		for(int i = 0; i <= 10; i++) { choiceCantidad.add(String.valueOf(i)); }

		// --- AÑADIR A LA VENTANA ---
		ventana.add(lblEvento);
		ventana.add(choiceEvento);

		ventana.add(lblNombre);
		ventana.add(txtNombre);

		ventana.add(lblEmail);
		ventana.add(txtEmail);

		ventana.add(lblTelefono);
		ventana.add(txtTelefono);

		ventana.add(lblCantidad);
		ventana.add(choiceCantidad);

		ventana.add(lblCategoria);
		ventana.add(choiceCategoria);

		// Precio Total
		ventana.add(new Label("")); 
		lblPrecioTotal.setFont(new Font("Arial", Font.BOLD, 16));
		lblPrecioTotal.setForeground(neon);
		ventana.add(lblPrecioTotal);

		// Botón
		ventana.add(new Label("")); 
		btnContinuar.setBackground(neon);
		btnContinuar.setForeground(Color.BLACK);
		btnContinuar.setFont(new Font("Arial", Font.BOLD, 14));
		ventana.add(btnContinuar);

		// Configuración ventana
		ventana.setSize(500, 600);
		ventana.setResizable(false);
		ventana.setLocationRelativeTo(null);
		ventana.setVisible(false);
	}
}
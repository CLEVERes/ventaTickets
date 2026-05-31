package es.studium;

import java.awt.Button;
import java.awt.Choice;
import java.awt.Color;
import java.awt.Dialog;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Label;

/**
 * Clase que genera la interfaz del menú de inicio.
 * Permite acceder a la información de los eventos y al formulario de compra de tickets.
 * * @author Klebert Rodriguez, Yedra de la Fuente
 */
public class VistaMenuPrincipal
{
	public Frame ventana = new Frame("E-Sport Management");
	private Label lblTituloMP = new Label("PANEL DE CONTROL", Label.CENTER);
	public Button btnInfo = new Button("Información de Eventos");
	public Button btnTicket = new Button("Sacar Ticket");
	
	public Dialog dlg = new Dialog(ventana, "Selección", true);
	private Label lblTituloDlg = new Label("Elige un evento:", Label.CENTER);
	public Choice choiceDlg = new Choice();
	public Button btnDlg = new Button("Confirmar");
	
	private Color fondoOscuro = new Color(30, 32, 38);
	private Color textoBlanco = new Color(240, 240, 240);
	private Color azulElectrico = new Color(0, 123, 255);
	private Color verdeEsmeralda = new Color(40, 167, 69);
	
	/**
	 * Constructor que configura el menú principal y el diálogo de selección de eventos.
	 */
	public VistaMenuPrincipal()
	{
		ventana.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 25));
		ventana.setBackground(fondoOscuro);
		
		lblTituloMP.setFont(new Font("Arial", Font.BOLD, 16));
		lblTituloMP.setForeground(textoBlanco);
		
		btnInfo.setBackground(azulElectrico);
		btnInfo.setForeground(Color.WHITE);
		btnInfo.setFont(new Font("Arial", Font.BOLD, 12));
		btnInfo.setPreferredSize(new java.awt.Dimension(150, 30));
		
		btnTicket.setBackground(verdeEsmeralda);
		btnTicket.setForeground(Color.WHITE);
		btnTicket.setFont(new Font("Arial", Font.BOLD, 12));
		btnTicket.setPreferredSize(new java.awt.Dimension(150, 30));
		
		ventana.add(lblTituloMP);
		ventana.add(btnInfo);
		ventana.add(btnTicket);
		
		ventana.setSize(260, 220);
		ventana.setResizable(false);		
		ventana.setLocationRelativeTo(null);
		
		dlg.setLayout(new FlowLayout(FlowLayout.CENTER, 20, 20));
		dlg.setBackground(fondoOscuro);
		
		lblTituloDlg.setForeground(textoBlanco);
		lblTituloDlg.setFont(new Font("Arial", Font.BOLD, 14));
		
		btnDlg.setBackground(azulElectrico);
		btnDlg.setForeground(Color.WHITE);
		
		dlg.add(lblTituloDlg);
		dlg.add(choiceDlg);
		dlg.add(btnDlg);
		
		dlg.setSize(250, 200);
		dlg.setResizable(false);		
		dlg.setLocationRelativeTo(ventana);
		
		ventana.setVisible(true);
	}
}
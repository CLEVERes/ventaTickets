package es.studium;

import java.awt.Button;
import java.awt.Choice;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Label;
import java.awt.TextField;

public class VistaTicket
{
	Frame ventana = new Frame("Información de Eventos");
	
	Choice choiceEvento = new Choice();
	
	Label lblNombre = new Label("Nombre: ");
	TextField txtNombre = new TextField(10);
	
	Label lblApellido= new Label("Apellidos: ");
	TextField txtApellido = new TextField(10);
	
	Label lblDni= new Label("Dni: ");
	TextField txtDni = new TextField(10);
	
	Label lblDireccion= new Label("Dirección: ");
	TextField txtDireccion = new TextField(10);
	
	Label lblCantidad = new Label("Cantidad: ");
	Choice choiceCantidad = new Choice();
	
	Label lblCategoria = new Label("Categoria: ");
	Choice choiceCategoria = new Choice();
	Label precio = new Label();
	
	Button btnContinuar = new Button("Continuar");


	
	public VistaTicket()
	{
		ventana.setLayout(new FlowLayout());
		
		
		ventana.add(choiceEvento);
		
		ventana.add(lblNombre);
		ventana.add(txtNombre);
		ventana.add(lblApellido);
		ventana.add(txtApellido);
		ventana.add(lblDni);
		ventana.add(txtDni);
		ventana.add(lblDireccion);
		ventana.add(txtDireccion);
		
		ventana.add(lblCantidad);
		for(int i = 0; i <= 10; i++)
		{
			choiceCantidad.add(String.valueOf(i));
		}
		
		ventana.add(choiceCantidad);
		
		ventana.add(lblCategoria);
		ventana.add(choiceCategoria);
		
		
		ventana.add(btnContinuar);

		
		ventana.setSize(800,600);
		ventana.setResizable(false);		
		ventana.setLocationRelativeTo(null);
		ventana.setVisible(false);

	}
}

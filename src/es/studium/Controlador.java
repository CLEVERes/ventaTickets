package es.studium;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.ItemEvent;
import java.awt.event.ItemListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

/**
 * Clase Controlador que gestiona la interacción entre el modelo y las vistas.
 * Implementa la lógica de eventos para la venta de tickets.
 * @author Klebert Rodriguez, Yedra de la Fuente
 */
public class Controlador extends WindowAdapter implements ActionListener, KeyListener, ItemListener
{
	Modelo modelo;
	VistaMenuPrincipal vistaMP;
	VistaInformacionEvento1 vistaInfo1;
	VistaInformacionEvento2 vistaInfo2;
	VistaTicket vistaTicket;
	VistaConfirmacion vistaConfi;

	/**
	 * Constructor que inicializa el modelo y la vista principal asignando los listeners.
	 * @param modelo  Instancia de la lógica de negocio.
	 * @param vistaMP Instancia de la ventana principal.
	 */
	public Controlador(Modelo modelo, VistaMenuPrincipal vistaMP)
	{
		this.modelo = modelo;
		this.vistaMP = vistaMP;

		this.vistaMP.ventana.addWindowListener(this);
		this.vistaMP.dlg.addWindowListener(this);
		this.vistaMP.btnInfo.addActionListener(this);
		this.vistaMP.btnTicket.addActionListener(this);
		this.vistaMP.btnDlg.addActionListener(this);
	}

	public void keyTyped(KeyEvent e) {}
	public void keyPressed(KeyEvent e) {}
	public void keyReleased(KeyEvent e) {}

	/**
	 * Gestiona las acciones de los botones de todas las vistas del programa.
	 * @param e Evento de acción.
	 */
	public void actionPerformed(ActionEvent e)
	{
		if (vistaMP != null)
		{
			// Abrir diálogo de selección de eventos
			if (e.getSource().equals(vistaMP.btnInfo))
			{
				vistaMP.choiceDlg = modelo.rellenarChoiceEventos(vistaMP.choiceDlg);
				vistaMP.dlg.setVisible(true);
			}
			// Confirmar elección en el diálogo y abrir la vista de información correspondiente
			else if (e.getSource().equals(vistaMP.btnDlg))
			{
				if(vistaMP.choiceDlg.getSelectedIndex() > 0)
				{
					if(vistaMP.choiceDlg.getSelectedIndex() == 1)
					{
						this.vistaInfo1 = new VistaInformacionEvento1();
						this.vistaInfo1.ventana.addWindowListener(this);
						this.vistaInfo1.btnVolver.addActionListener(this);
						modelo.rellenarVista1(vistaInfo1);
						vistaMP.dlg.dispose();
						vistaMP.ventana.setVisible(false);
					}
					if(vistaMP.choiceDlg.getSelectedIndex() == 2)
					{
						this.vistaInfo2 = new VistaInformacionEvento2();
						this.vistaInfo2.ventana.addWindowListener(this);
						this.vistaInfo2.btnVolver.addActionListener(this);
						modelo.rellenarVista2(vistaInfo2);
						vistaMP.dlg.dispose();
						vistaMP.ventana.setVisible(false);
					}
				}
			}
			// Abrir el formulario de compra de tickets
			else if (e.getSource().equals(vistaMP.btnTicket))
			{
				this.vistaTicket = new VistaTicket();
				this.vistaTicket.ventana.addWindowListener(this);
				this.vistaTicket.choiceCategoria.addItemListener(this);
				this.vistaTicket.choiceCantidad.addItemListener(this);
				this.vistaTicket.btnContinuar.addActionListener(this);
				vistaTicket.choiceEvento = modelo.rellenarChoiceEventos(vistaTicket.choiceEvento);
				vistaTicket.choiceCategoria = modelo.rellenarChoiceCategorias(vistaTicket.choiceCategoria);
				vistaTicket.ventana.setVisible(true);
				vistaMP.ventana.setVisible(false);
			}
		}
		
		// Botón volver en las vistas de información
		if (vistaInfo1 != null)
		{
			if (e.getSource().equals(vistaInfo1.btnVolver))
			{
				vistaMP.ventana.setVisible(true);
				vistaInfo1.ventana.dispose();
			}
		}
		if (vistaInfo2 != null)
		{
			if (e.getSource().equals(vistaInfo2.btnVolver))
			{
				vistaMP.ventana.setVisible(true);
				vistaInfo2.ventana.dispose();
			}
		}
		
		// Procesar datos del formulario y mostrar ventana de confirmación
		if (vistaTicket != null)
		{
			if (e.getSource().equals(vistaTicket.btnContinuar))
			{
				if (vistaTicket.choiceCategoria.getSelectedIndex() > 0 && vistaTicket.choiceCantidad.getSelectedIndex() > 0)
				{
					modelo.fk1 = vistaTicket.choiceEvento.getSelectedIndex();
					modelo.fk2 = vistaTicket.choiceCategoria.getSelectedIndex();
					modelo.cantidad = vistaTicket.choiceCantidad.getSelectedIndex();
					float cantidadTickets = Float.parseFloat(vistaTicket.choiceCantidad.getSelectedItem());
					float precioCategoria = Float.parseFloat(vistaTicket.choiceCategoria.getSelectedItem().split(" - ")[1]);
					modelo.precioTotal = cantidadTickets * precioCategoria;
					this.vistaConfi = new VistaConfirmacion();
					this.vistaConfi.ventana.addWindowListener(this);
					this.vistaConfi.dlg.addWindowListener(this);
					this.vistaConfi.btnPago.addActionListener(this);
					this.vistaConfi.btnCancelar.addActionListener(this);
					if(vistaTicket.choiceCategoria.getSelectedIndex() == 1)
					{
						int tipoEvento = 1;
						modelo.rellenarVistaConfi(vistaConfi, tipoEvento);
					}
					else if(vistaTicket.choiceCategoria.getSelectedIndex() == 2)
					{
						int tipoEvento = 2;
						modelo.rellenarVistaConfi(vistaConfi, tipoEvento);
					}
					vistaConfi.lblNombre.setText("NOMBRE: " + vistaTicket.txtNombre.getText());
					vistaConfi.lblEmail.setText("EMAIL: " + vistaTicket.txtEmail.getText());
					vistaConfi.lblTelefono.setText("TELEFONO: " + vistaTicket.txtTelefono.getText());
					vistaConfi.lblCategoria.setText("Categoria: " + vistaTicket.choiceCategoria.getSelectedItem().split(" - ")[0]);
					vistaConfi.lblPrecio.setText("Precio: " + vistaTicket.choiceCategoria.getSelectedItem().split(" - ")[1] + " €");
					vistaConfi.lblCantidad.setText("Tickets: " + vistaTicket.choiceCantidad.getSelectedItem());
					vistaConfi.lblPrecioTotal.setText(vistaTicket.lblPrecioTotal.getText());
					this.vistaConfi.ventana.setVisible(true);
					vistaTicket.ventana.setVisible(false);
				}
			}
		}
		
		if (vistaConfi != null)
		{
			// Cancelar compra y resetear formulario de tickets
			if (e.getSource().equals(vistaConfi.btnCancelar))
			{
				vistaTicket.choiceEvento.select(0);
				vistaTicket.choiceCantidad.select(0);
				vistaTicket.choiceCategoria.select(0);
				vistaTicket.txtNombre.setText("");
				vistaTicket.txtEmail.setText("");
				vistaTicket.txtTelefono.setText("");
				vistaTicket.lblPrecioTotal.setText("Precio Total: 0.00 €");
				vistaTicket.ventana.setVisible(true);
				vistaConfi.ventana.dispose();
			}
			// Confirmar inserción en BD y mostrar mensaje de éxito o error
			else if (e.getSource().equals(vistaConfi.btnPago))
			{
				modelo.insertTicket(vistaConfi);
				if(modelo.error == true)
				{
					vistaConfi.lblDlg.setText("Error al realizar la compra");
					vistaConfi.dlg.setVisible(true);
					modelo.error = false;
				}
				else if(modelo.error == false)
				{
					vistaConfi.lblDlg.setText("Pago Confirmado, tu ticket sera enviado al siguiente email: " + vistaConfi.lblEmail.getText());
					vistaConfi.dlg.setVisible(true);
				}
			}
		}
	}

	/**
	 * Gestiona el cierre de las ventanas y diálogos del programa.
	 * @param e Evento de ventana.
	 */
	public void windowClosing(WindowEvent e)
	{
		if (vistaMP != null && e.getSource().equals(vistaMP.ventana))
		{
			System.exit(0);
		}
		else if (vistaMP != null && e.getSource().equals(vistaMP.dlg))
		{
			vistaMP.dlg.dispose();
		}
		else if (vistaInfo1 != null && e.getSource().equals(vistaInfo1.ventana))
		{
			vistaMP.ventana.setVisible(true);
			vistaInfo1.ventana.dispose();
		}
		else if (vistaInfo2 != null && e.getSource().equals(vistaInfo2.ventana))
		{
			vistaMP.ventana.setVisible(true);
			vistaInfo2.ventana.dispose();
		}
		else if (vistaTicket != null && e.getSource().equals(vistaTicket.ventana))
		{
			vistaMP.ventana.setVisible(true);
			vistaTicket.ventana.dispose();
		}
		else if (vistaConfi != null && e.getSource().equals(vistaConfi.ventana))
		{
			vistaTicket.choiceEvento.select(0);
			vistaTicket.choiceCantidad.select(0);
			vistaTicket.choiceCategoria.select(0);
			vistaTicket.txtNombre.setText("");
			vistaTicket.txtEmail.setText("");
			vistaTicket.txtTelefono.setText("");
			vistaTicket.lblPrecioTotal.setText("Precio Total: 0.00 €");
			vistaTicket.ventana.setVisible(true);
			vistaConfi.ventana.dispose();
		}
		else if (vistaConfi != null && e.getSource().equals(vistaConfi.dlg))
		{
			vistaMP.ventana.setVisible(true);
			vistaConfi.dlg.dispose();
			vistaConfi.ventana.dispose();
			vistaTicket.ventana.dispose();
		}
	}

	/**
	 * Actualiza el precio total en la vista cuando cambia la selección de categoría o cantidad.
	 * @param e Evento de cambio de item.
	 */
	public void itemStateChanged(ItemEvent e)
	{
		if (e.getSource().equals(vistaTicket.choiceCategoria))
		{
			if (vistaTicket.choiceCategoria.getSelectedIndex() > 0 && vistaTicket.choiceCantidad.getSelectedIndex() > 0)
			{
				float cantidadTickets = Float.parseFloat(vistaTicket.choiceCantidad.getSelectedItem());
				float precioCategoria = Float.parseFloat(vistaTicket.choiceCategoria.getSelectedItem().split(" - ")[1]);
				float precioTotal = cantidadTickets * precioCategoria;
				vistaTicket.lblPrecioTotal.setText("Precio Total: " + String.format("%.2f", precioTotal) + " €");
				vistaTicket.ventana.repaint();
			}
		}
		else if (e.getSource().equals(vistaTicket.choiceCantidad))
		{
			if (vistaTicket.choiceCategoria.getSelectedIndex() > 0 && vistaTicket.choiceCantidad.getSelectedIndex() > 0)
			{
				float cantidadTickets = Float.parseFloat(vistaTicket.choiceCantidad.getSelectedItem());
				float precioCategoria = Float.parseFloat(vistaTicket.choiceCategoria.getSelectedItem().split(" - ")[2]);
				float precioTotal = cantidadTickets * precioCategoria;
				vistaTicket.lblPrecioTotal.setText("Precio Total: " + String.format("%.2f", precioTotal) + " €");
				vistaTicket.ventana.repaint();
			}
		}
	}
}
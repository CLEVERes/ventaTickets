package es.studium;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class Controlador extends WindowAdapter implements ActionListener, KeyListener
{
	// clases
	Modelo modelo;
	VistaMenuPrincipal vistaMP;
	VistaInformacionEvento1 vistaInfo1;
	VistaInformacionEvento2 vistaInfo2;
	VistaTicket vistaTicket;
	VistaConfirmacion vistaConfi;
	VistaAgradecimiento vistaFinal;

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

	public void keyTyped(KeyEvent e)
	{
	}

	public void keyPressed(KeyEvent e)
	{
	}

	public void keyReleased(KeyEvent e)
	{
	}

	public void actionPerformed(ActionEvent e)
	{
		if (vistaMP != null)
		{
			if (e.getSource().equals(vistaMP.btnInfo))
			{
				vistaMP.choiceDlg = modelo.rellenarChoiceMPDlg(vistaMP.choiceDlg);
				vistaMP.dlg.setVisible(true);
			} 
			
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
			
			else if (e.getSource().equals(vistaMP.btnTicket))
			{
				this.vistaTicket = new VistaTicket();
				this.vistaTicket.ventana.addWindowListener(this);
				vistaTicket.choiceEvento = modelo.rellenarChoiceMPDlg(vistaTicket.choiceEvento);
				vistaTicket.ventana.setVisible(true);
				vistaMP.ventana.setVisible(false);
			}
		}
		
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
		
	}
	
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
	}

}

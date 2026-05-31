package es.studium;

/**
 * Esta clase se encarga de dar inicio al programa
 * 
 * @author Klebert Rodriguez, Yedra de la Fuente
 */

public class Principal
{
	public static void main(String[] args)
	{
		new Controlador(new Modelo(), new VistaMenuPrincipal());
	}

}

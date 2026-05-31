package es.studium;

import java.awt.Choice;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Clase que gestiona la conexión a la base de datos y la persistencia de los tickets.
 * @author Klebert Rodriguez, Yedra de la Fuente
 */
public class Modelo
{
	String driver = "com.mysql.cj.jdbc.Driver";
	String url = "jdbc:mysql://localhost:3306/practicaFinalED";
	String user = "practicaFinalED";
	String password = "Studium2025#";
	String sentenciaSQL = "";

	Connection connection = null;
	Statement statement = null;
	PreparedStatement preparedStatement = null;
	ResultSet resultSet = null;
	
	/** ID del evento seleccionado */
	int fk1;
	/** ID de la categoría seleccionada */
	int fk2;
	/** Número de entradas */
	int cantidad;
	/** Coste total de la compra */
	float precioTotal;
	/** Estado de error de la última operación */
	boolean error = false;

	/**
	 * Constructor que carga el driver de base de datos.
	 */
	public Modelo()
	{
		try
		{
			Class.forName(driver);
		}
		catch (ClassNotFoundException cnfe)
		{
			cnfe.printStackTrace();
		}
	}

	/**
	 * Rellena un Choice con los nombres de los eventos disponibles.
	 * @param chc Componente Choice a rellenar.
	 * @return El Choice con los nombres de eventos cargados.
	 */
	public Choice rellenarChoiceEventos(Choice chc)
	{
		chc.removeAll();
		try
		{
			connection = DriverManager.getConnection(url, user, password);
			statement = connection.createStatement();
			sentenciaSQL = "select * from eventos";
			resultSet = statement.executeQuery(sentenciaSQL);
			chc.add("Selecciona un Evento");
			while (resultSet.next())
			{
				chc.add(resultSet.getString("nombreEvento"));
			}
			resultSet.close();
			statement.close();
			connection.close();
		}
		catch (SQLException se)
		{
			se.printStackTrace();
		}
		return chc;
	}

	/**
	 * Rellena un Choice con las categorías y sus precios.
	 * @param chc Componente Choice a rellenar.
	 * @return El Choice con el formato "Categoría - Precio".
	 */
	public Choice rellenarChoiceCategorias(Choice chc)
	{
		chc.removeAll();
		try
		{
			connection = DriverManager.getConnection(url, user, password);
			statement = connection.createStatement();
			sentenciaSQL = "select * from categorias";
			resultSet = statement.executeQuery(sentenciaSQL);
			chc.add("Selecciona una Categoria");
			while (resultSet.next())
			{
				chc.add(resultSet.getString("nombreCategoria") + " - " + resultSet.getString("precioCategoria"));
			}
			resultSet.close();
			statement.close();
			connection.close();
		}
		catch (SQLException se)
		{
			se.printStackTrace();
		}
		return chc;
	}

	/**
	 * Carga la información del evento 1 en los labels de la vista.
	 * @param vista Ventana de información del primer evento.
	 */
	public void rellenarVista1(VistaInformacionEvento1 vista)
	{
		try
		{
			connection = DriverManager.getConnection(url, user, password);
			statement = connection.createStatement();
			sentenciaSQL = "select idEvento, nombreEvento, descripcionEvento, date_format(fechaEvento, '%d/%m/%Y') as 'fechaE', horarioEvento, ubicacionEvento from eventos where idEvento = 1";
			resultSet = statement.executeQuery(sentenciaSQL);
			while (resultSet.next())
			{
				vista.lblNombre.setText("Nombre del Evento: " + resultSet.getString("nombreEvento"));
				vista.lblDescripcion.setText("Descripcion del Evento: " + resultSet.getString("descripcionEvento"));
				vista.lblFecha.setText("Fecha del Evento: " + resultSet.getString("fechaE"));
				vista.lblHorario.setText("Horario del Evento: " + resultSet.getString("horarioEvento"));
				vista.lblUbicacion.setText("Ubicacion del Evento: " + resultSet.getString("ubicacionEvento"));
			}
			resultSet.close();
			statement.close();
			connection.close();
		}
		catch (SQLException se)
		{
			se.printStackTrace();
		}
	}

	/**
	 * Carga la información del evento 2 en los labels de la vista.
	 * @param vista Ventana de información del segundo evento.
	 */
	public void rellenarVista2(VistaInformacionEvento2 vista)
	{
		try
		{
			connection = DriverManager.getConnection(url, user, password);
			statement = connection.createStatement();
			sentenciaSQL = "select idEvento, nombreEvento, descripcionEvento, date_format(fechaEvento, '%d/%m/%Y') as 'fechaE', horarioEvento, ubicacionEvento from eventos where idEvento = 2";
			resultSet = statement.executeQuery(sentenciaSQL);
			while (resultSet.next())
			{
				vista.lblNombre.setText("Nombre del Evento: " + resultSet.getString("nombreEvento"));
				vista.lblDescripcion.setText("Descripcion del Evento: " + resultSet.getString("descripcionEvento"));
				vista.lblFecha.setText("Fecha del Evento: " + resultSet.getString("fechaE"));
				vista.lblHorario.setText("Horario del Evento: " + resultSet.getString("horarioEvento"));
				vista.lblUbicacion.setText("Ubicacion del Evento: " + resultSet.getString("ubicacionEvento"));
			}
			resultSet.close();
			statement.close();
			connection.close();
		}
		catch (SQLException se)
		{
			se.printStackTrace();
		}
	}

	/**
	 * Carga los datos de un evento en la pantalla de confirmación.
	 * @param vista Ventana de confirmación.
	 * @param tipoEvento ID del evento a consultar.
	 */
	public void rellenarVistaConfi(VistaConfirmacion vista, int tipoEvento)
	{
		try
		{
			connection = DriverManager.getConnection(url, user, password);
			statement = connection.createStatement();
			if (tipoEvento == 1)
			{
				sentenciaSQL = "select nombreEvento, date_format(fechaEvento, '%d/%m/%Y') as 'fechaE', horarioEvento, ubicacionEvento from eventos where idEvento = 1";
			}
			else if (tipoEvento == 2)
			{
				sentenciaSQL = "select nombreEvento, date_format(fechaEvento, '%d/%m/%Y') as 'fechaE', horarioEvento, ubicacionEvento from eventos where idEvento = 2";
			}
			resultSet = statement.executeQuery(sentenciaSQL);
			while (resultSet.next())
			{
				vista.lblEvento.setText("Nombre del Evento: " + resultSet.getString("nombreEvento"));
				vista.lblFecha.setText("Fecha del Evento: " + resultSet.getString("fechaE"));
				vista.lblHorario.setText("Horario del Evento: " + resultSet.getString("horarioEvento"));
				vista.lblUbicacion.setText("Ubicacion del Evento: " + resultSet.getString("ubicacionEvento"));
			}
			resultSet.close();
			statement.close();
			connection.close();
		}
		catch (SQLException se)
		{
			se.printStackTrace();
		}
	}

	/**
	 * Inserta un nuevo registro de ticket en la base de datos.
	 * @param vista Vista de confirmación para obtener datos contextuales.
	 */
	public void insertTicket(VistaConfirmacion vista)
	{
		error = false;
		SimpleDateFormat formatoSQL = new SimpleDateFormat("yyyy-MM-dd");
		String ahora = formatoSQL.format(new Date());
		try
		{
			connection = DriverManager.getConnection(url, user, password);
			sentenciaSQL = "insert into tickets values(null, ?, ?, ?, ?, ?)";
			preparedStatement = connection.prepareStatement(sentenciaSQL);
			preparedStatement.setString(1, ahora);
			preparedStatement.setInt(2, cantidad);
			preparedStatement.setFloat(3, precioTotal);
			preparedStatement.setInt(4, fk1);
			preparedStatement.setInt(5, fk2);
			preparedStatement.executeUpdate();
			preparedStatement.close();
			connection.close();
		}
		catch (SQLException se)
		{
			se.printStackTrace();
			error = true;
		}
	}
}
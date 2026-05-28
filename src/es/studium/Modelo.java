package es.studium;

import java.awt.Choice;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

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

	public Choice rellenarChoiceMPDlg(Choice chc)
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
				chc.add(resultSet.getString("idEvento") + " - " + resultSet.getString("nombreEvento"));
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
}
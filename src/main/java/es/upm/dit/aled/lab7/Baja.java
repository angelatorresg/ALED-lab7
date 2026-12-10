package es.upm.dit.aled.lab7;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * Servlet implementation class Baja
 */
@WebServlet("/baja")
public class Baja extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public Baja() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		InputStream file = getServletContext().getResourceAsStream("/baja.html");
		InputStreamReader reader1 = new InputStreamReader(file);
		BufferedReader html = new BufferedReader(reader1);

		String pagina = ""; 
		String linea;
		while((linea = html.readLine()) != null) {
			pagina += linea;
		}
		
		PacienteRepository repo = (PacienteRepository) getServletContext().getAttribute("repo");
		
		for (Paciente p : repo.getPacientes()) {
		    pagina = pagina.replace("</select>", "<option value='" + p.getDni() + "'>" + 
		    		p.getNombre() + " " + p.getApellido() + "</option></select>");
		}
		
		PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println(pagina);
		out.close();		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String dni = request.getParameter("paciente");

		PacienteRepository repo = (PacienteRepository) getServletContext().getAttribute("repo");

		String mensaje;

	    if (repo.findByDni(dni) != null) {
	        repo.removePaciente(dni);
	        mensaje = "<h2 style='color:green'>Paciente con DNI " + dni + " ha sido eliminado</h2>";
	    } else {
	        mensaje = "<h2 style='color:red'>Error: el paciente no existe</h2>";
	    }
	
	    // Leer el fichero baja.html
	    InputStream file = getServletContext().getResourceAsStream("/baja.html");
	    InputStreamReader reader1 = new InputStreamReader(file);
	    BufferedReader html = new BufferedReader(reader1);
	
	    String pagina = "";
	    String linea;
	
	    while ((linea = html.readLine()) != null) {
	        pagina += linea;
	    }
	
	    pagina = pagina.replace("<h2></h2>", mensaje);
	
	    for (Paciente paciente : repo.getPacientes()) {
	        pagina = pagina.replace("</select>", "<option value='" + paciente.getDni() + "'>" +
	                paciente.getNombre() + " " + paciente.getApellido() + "</option></select>");
	    }
	
	    PrintWriter out = response.getWriter();
		response.setContentType("text/html");
		out.println(pagina);
		out.close();
	}

}

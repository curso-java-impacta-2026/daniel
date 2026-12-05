package br.com.impacta.prateleiradigital.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

import br.com.impacta.prateleiradigital.controle.FilmeController;

/**
 * Servlet implementation class ExcluirServlet
 */
@WebServlet("/excluir")
public class ExcluirServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private final FilmeController controller = new FilmeController();   
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		int id = Integer.parseInt(request.getParameter("id"));
		
		try {
			if (controller.excluirFilme(id)==1) {
				response.sendRedirect(request.getContextPath() + "/filmes");
			} else {
			response.sendError(500, "NÃO FOI POSSIVEL EXCLUIR O FILME");
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		
		
	}

}

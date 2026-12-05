package br.com.impacta.prateleiradigital.web;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.SQLException;

import br.com.impacta.prateleiradigital.controle.FilmeController;
import br.com.impacta.prateleiradigital.negocio.Filme;

/**
 * Servlet implementation class FilmeServlet
 */
@WebServlet("/filmes")
public class FilmeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private final FilmeController controller = new FilmeController();
	
	
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		try {
			
			request.setAttribute("filmes", controller.listaDeFilmes());
			
			request.getRequestDispatcher("/WEB-INF/views/filmes.jsp").forward(request, response);
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		request.setCharacterEncoding("UTF-8");
		
		try {
			String url = request.getParameter("url");
			Filme f = new Filme(
					request.getParameter("titulo"), request.getParameter("diretores"),
					Double.parseDouble(request.getParameter("nota")), Integer.parseInt(request.getParameter("duracao")),
					Integer.parseInt(request.getParameter("ano")), request.getParameter("generos"),
					Integer.parseInt(request.getParameter("numVotos")), url == null ? "" : url);
			
			if (controller.cadastroDeFilme(f) == 1) {
				response.sendRedirect(request.getContextPath() + "/filmes");
			} else {
				response.sendError(500, "NÃO FOI POSSIVEL CADASTRAR O FILME");
			}
			
			
		} catch (NumberFormatException e) {
			response.sendError(400, "Confira os campos numericos");
		} catch (SQLException e) {
			throw new ServletException("Erro ao cadastrar o filme!!", e);
		}
		
	}

}

package com.exercice.servlets;

import java.io.IOException;
import java.util.List;

import com.exercice.dao.EtudiantDAO;
import com.exercice.models.Etudiant;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

/**
 * Servlet implementation class etudiant
 */
@WebServlet("/index")
public class etudiant extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public etudiant() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		EtudiantDAO dao = new EtudiantDAO();
		List<Etudiant> listeEtudiants = dao.findAll();
		

        request.setAttribute("etudiants", listeEtudiants);
		RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/index.jsp");
	    dispatcher.forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    try {
	       
	        String nom = request.getParameter("nom");
	        String prenom = request.getParameter("prenom");
	        int age = Integer.parseInt(request.getParameter("age"));
	        double moyenne = Double.parseDouble(request.getParameter("moyenne"));

	        
	        Etudiant etudiant = new Etudiant(nom, prenom, age, moyenne);

	        
	        EtudiantDAO dao = new EtudiantDAO();
	        dao.insert(etudiant);

	        
	        request.setAttribute("message", "Étudiant ajouté avec succès ✅");

	    } catch (Exception e) {
	        e.printStackTrace();
	        request.setAttribute("erreur", "Erreur lors de l'ajout de l'étudiant ❌");
	    }

	    
	    doGet(request, response);
	}

}

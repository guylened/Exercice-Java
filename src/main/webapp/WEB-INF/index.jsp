<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Liste des Étudiants</title>
<style>
        body { font-family: Arial; max-width: 800px; margin: 50px auto; }
        .card { border: 2px solid #007bff; padding: 20px; border-radius: 10px; margin-bottom: 20px; }
        .info { margin: 10px 0; }
        .label { font-weight: bold; color: #555; }
        .mention { color: white; padding: 5px 10px; border-radius: 5px; }
        h1 { text-align: center; color: #007bff; }
        .form-container { background: #f8f9fa; padding: 20px; border-radius: 10px; margin-bottom: 30px; }
        input { padding: 8px; margin: 5px; border: 1px solid #ccc; border-radius: 5px; }
        button { background: #007bff; color: white; padding: 10px 20px; border: none; border-radius: 5px; cursor: pointer; }
        button:hover { background: #0056b3; }
        .message { background: #28a745; color: white; padding: 10px; border-radius: 5px; margin-bottom: 20px; }
        .erreur { background: #dc3545; color: white; padding: 10px; border-radius: 5px; margin-bottom: 20px; }
</style>
</head>
<body>
<h1>Liste des Étudiants</h1>
<!-- Messages -->
<c:if test="${not empty message}">
<div class="message">${message}</div>
</c:if>
<c:if test="${not empty erreur}">
<div class="erreur">${erreur}</div>
</c:if>
<!-- Formulaire d'ajout -->
<div class="form-container">
<h2>Ajouter un étudiant</h2>
<form method="post" action="index">
<input type="text" name="nom" placeholder="Nom" required>
<input type="text" name="prenom" placeholder="Prénom" required>
<input type="number" name="age" placeholder="Âge" min="1" max="100" required>
<input type="number" name="moyenne" placeholder="Moyenne" step="0.01" min="0" max="20" required>
<button type="submit">Ajouter</button>
</form>
</div>
<c:forEach var="etudiant" items="${etudiants}" varStatus="status">
<div class="card">
<h2>Étudiant ${status.index + 1}</h2>
<div class="info">
<span class="label">Nom :</span> ${etudiant.nom}
</div>
<div class="info">
<span class="label">Prénom :</span> ${etudiant.prenom}
</div>
<div class="info">
<span class="label">Âge :</span> ${etudiant.age} ans
</div>
<div class="info">
<span class="label">Moyenne :</span> ${etudiant.moyenne}/20
</div>
<div class="info">
<span class="label">Mention :</span>
<c:choose>
<c:when test="${etudiant.moyenne >= 16}">
<span class="mention" style="background: #28a745;">Très Bien</span>
</c:when>
<c:when test="${etudiant.moyenne >= 14}">
<span class="mention" style="background: #17a2b8;">Bien</span>
</c:when>
<c:when test="${etudiant.moyenne >= 12}">
<span class="mention" style="background: #ffc107;">Assez Bien</span>
</c:when>
<c:when test="${etudiant.moyenne >= 10}">
<span class="mention" style="background: #6c757d;">Passable</span>
</c:when>
<c:otherwise>
<span class="mention" style="background: #dc3545;">Insuffisant</span>
</c:otherwise>
</c:choose>
</div>
</div>
</c:forEach>
</body>
</html>
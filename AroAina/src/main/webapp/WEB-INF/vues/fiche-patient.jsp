<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Fiche patient</title>
</head>
<body>
    <h1>Fiche patient</h1>

    <table border="1">
        <tr><th>ID</th><td><c:out value="${patient.id}"/></td></tr>
        <tr><th>Nom</th><td><c:out value="${patient.nom}"/></td></tr>
        <tr><th>Prénom</th><td><c:out value="${patient.prenom}"/></td></tr>
        <tr><th>Mail</th><td><c:out value="${patient.mail}"/></td></tr>
        <tr><th>Contact</th><td><c:out value="${patient.contact}"/></td></tr>
        <tr><th>Poids (kg)</th><td><c:out value="${patient.poids}"/></td></tr>
        <tr><th>Taille (cm)</th><td><c:out value="${patient.taille}"/></td></tr>
        <tr><th>Groupe sanguin</th><td><c:out value="${patient.groupeSanguin}"/></td></tr>
    </table>

    <p><a href="${pageContext.request.contextPath}/patients">Retour à la liste</a></p>
</body>
</html>

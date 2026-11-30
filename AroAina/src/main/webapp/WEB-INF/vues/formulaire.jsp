<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Aro-Aina</title>
</head>
<body>
    <form method="post"action="${pageContext.request.contextPath}${empty patient.id ? '/patients/creer' : '/patients/modifier'}">
        <c:if test="${not empty patient.id}">
            <input type="hidden" name="id" value="${patient.id}">
        </c:if>
        <p>Nom : <input type="text" name="nom" value="<c:out value='${patient.nom}'/>" required></p>
        <p>Prénom : <input type="text" name="prenom" value="<c:out value='${patient.prenom}'/>" required></p>
        <p>Mail : <input type="email" name="mail" value="<c:out value='${patient.mail}'/>" required></p>
        <p>Contact : <input type="text" name="contact" value="<c:out value='${patient.contact}'/>"></p>
        <p>Poids (kg) : <input type="number" step="any" name="poids" value="<c:out value='${patient.poids}'/>" required></p>
        <p>Taille (cm) : <input type="number" step="any" name="taille" value="<c:out value='${patient.taille}'/>" required></p>
        <p>Groupe sanguin : <input type="text" name="groupeSanguin" maxlength="3" value="<c:out value='${patient.groupeSanguin}'/>"></p>

        <button type="submit">Enregistrer</button>
        <a href="${pageContext.request.contextPath}/patients">Annuler</a>
    </form>
</body>
</html>

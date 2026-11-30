<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Liste des patients</title>
</head>
<body>
    <h1>Liste des patients</h1>
    <p><a href="${pageContext.request.contextPath}/patients/creer">Ajouter un patient</a></p>

    <table border="1">
        <tr>
            <th>ID</th>
            <th>Nom</th>
            <th>Prénom</th>
            <th>Mail</th>
            <th>Contact</th>
            <th colspan="3">Actions</th>
        </tr>
        <c:forEach var="p" items="${liste}">
            <tr>
                <td><c:out value="${p.id}"/></td>
                <td><c:out value="${p.nom}"/></td>
                <td><c:out value="${p.prenom}"/></td>
                <td><c:out value="${p.mail}"/></td>
                <td><c:out value="${p.contact}"/></td>
                <td><c:out value="${p.groupeSanguin}"/></td>
                <td>
                    <form method="get" action="${pageContext.request.contextPath}/patients/voir">
                        <input type="hidden" name="id" value="${p.id}">
                        <button type="submit">Voir</button>
                    </form>
                </td>
                <td>
                    <form method="get" action="${pageContext.request.contextPath}/patients/modifier">
                        <input type="hidden" name="id" value="${p.id}">
                        <button type="submit">Modifier</button>
                    </form>
                </td>
                <td>
                    <form method="post" action="${pageContext.request.contextPath}/patients/supprimer">
                        <input type="hidden" name="id" value="${p.id}">
                        <button type="submit">Supprimer</button>
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>
</body>
</html>



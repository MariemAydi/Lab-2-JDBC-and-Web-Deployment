<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Students</title>
</head>
<body>

    <h1>Student list</h1>

    <p>Welcome to the student list page.</p>
    <hr>

    <h2>1. Expression Language (EL)</h2>

    <p>Nom recupere depuis l'URL : ${param.name}</p>

    <hr>
    
    <h2>2. Verification du parametre name</h2>

    <c:if test="${empty param.name}">
        <p>Aucun nom n'a ete fourni !</p>
    </c:if>
    <c:if test="${not empty param.name}">
        <p>Bonjour <c:out value="${param.name}" /></p>
    </c:if>
    
    <hr>

    <h2>4. Affichage des nombres de 1 a 5</h2>

    <c:forEach var="i" begin="1" end="5">
        <p>Nombre : ${i}</p>
    </c:forEach>

    <hr>

    <h2>5. Utilisation de c:set</h2>

    <c:set var="message"
           value="Bienvenue dans StudentWeb !" />

    <p>Message stocke : ${message}</p>

    <hr>

    

    <a href="index.jsp">Back to Home</a>

</body>
</html>

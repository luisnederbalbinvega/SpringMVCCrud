<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<!DOCTYPE html>
<html>
<head>
    <title>Lista de Empleados</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="container mt-4">

<h2>Listado de Empleados</h2>

<a href="${pageContext.request.contextPath}/empleados/nuevo" class="btn btn-primary mb-3">
    Nuevo Empleado
</a>

<table class="table table-bordered table-hover">

    <thead class="table-dark">
    <tr>
        <th>ID</th>
        <th>Nombres</th>
        <th>Apellidos</th>
        <th>Correo</th>
        <th>Teléfono</th>
        <th>Salario</th>
        <th>Acciones</th>
    </tr>
    </thead>

    <tbody>

    <c:forEach var="e" items="${empleados}">

        <tr>
            <td>${e.id}</td>
            <td>${e.nombres}</td>
            <td>${e.apellidos}</td>
            <td>${e.correo}</td>
            <td>${e.telefono}</td>
            <td>${e.salario}</td>

            <td>
                <a href="${pageContext.request.contextPath}/empleados/editar/${e.id}"
                   class="btn btn-warning btn-sm">
                    Editar
                </a>

                <a href="${pageContext.request.contextPath}/empleados/eliminar/${e.id}"
                   class="btn btn-danger btn-sm"
                   onclick="return confirm('¿Eliminar este empleado?')">
                    Eliminar
                </a>
            </td>
        </tr>

    </c:forEach>

    </tbody>

</table>

</body>
</html>
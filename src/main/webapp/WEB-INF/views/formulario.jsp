<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>

<!DOCTYPE html>
<html>
<head>
    <title>Formulario Empleado</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">

</head>

<body class="container mt-4">

<h2>Formulario Empleado</h2>

<form:form method="post"
           action="${pageContext.request.contextPath}/empleados/guardar"
           modelAttribute="empleado">

    <form:hidden path="id"/>

    <div class="mb-3">
        <label>Nombres</label>
        <form:input path="nombres" class="form-control"/>
    </div>

    <div class="mb-3">
        <label>Apellidos</label>
        <form:input path="apellidos" class="form-control"/>
    </div>

    <div class="mb-3">
        <label>Correo</label>
        <form:input path="correo" class="form-control"/>
    </div>

    <div class="mb-3">
        <label>Teléfono</label>
        <form:input path="telefono" class="form-control"/>
    </div>

    <div class="mb-3">
        <label>Salario</label>
        <form:input path="salario" class="form-control"/>
    </div>

    <button type="submit" class="btn btn-success">
        Guardar
    </button>

    <a href="${pageContext.request.contextPath}/empleados" class="btn btn-secondary">
        Volver
    </a>
    
</form:form>

</body>
</html>
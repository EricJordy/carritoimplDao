<%--
  Autor: Eric Campoverde
  Fecha y versión: 19/11/2025  Versión: 1.0
  Descripción: Página JSP que muestra el formulario de inicio de sesión.
  Cumple el requerimiento de Permitir al usuario ingresar sus credenciales -usuario y contraseña
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java"%>

<html>
<head>
    <title>Iniciar Sesión</title>
    <!-- Hoja de estilos general del proyecto -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>

<!-- Contenedor visual del formulario de login, centrado y con estilos -->
<div class="login-container">
    <h1 class="login-title">Iniciar Sesión</h1>

    <!--
      Formulario de autenticación.
      Método POST para enviar las credenciales de forma segura.
      Acción dirigida al servlet "/login" encargado de validar.
    -->
    <form class="login-form" action="login" method="post">

        <!-- Campo para ingresar el nombre de usuario -->
        <div class="form-group">
            <label for="user">Usuario</label>
            <input
                    type="text"
                    id="user"
                    name="user"
                    placeholder="Ingrese su usuario"
                    required>
        </div>

        <!-- Campo para ingresar la contraseña del usuario -->
        <div class="form-group">
            <label for="password">Contraseña</label>
            <input
                    type="password"
                    id="password"
                    name="password"
                    placeholder="Ingrese su contraseña"
                    required>
        </div>

        <!-- Botón que envía el formulario al servlet de login -->
        <div class="form-group">
            <input type="submit" class="submit-btn" value="Entrar">
        </div>
    </form>
</div>
</body>
</html>

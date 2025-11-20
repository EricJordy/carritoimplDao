<%--
  Autor: Eric Campoverde
  Fecha y versión: 19/11/2025  Versión: 1.0
  Descripción: Página JSP que muestra el detalle del carrito de compras.
  Visualiza los productos agregados al carrito.
  Muestra la cantidad, precio unitario, subtotal, IVA y total con IVA.
  Permite seguir comprando, generar factura en PDF y volver al inicio.
--%>

<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="models.DetalleCarro" %>
<%@ page import="models.ItemCarro" %>
<%@ page import="java.text.DecimalFormat" %>

<%
    // Se obtiene el objeto DetalleCarro desde la sesión.
    // Este objeto contiene la lista de productos añadidos al carrito.
    DetalleCarro detalleCarro = (DetalleCarro) session.getAttribute("carro");

    // Formateador para mostrar montos con dos decimales.
    DecimalFormat df = new DecimalFormat("#,##0.00");
%>

<html>
<head>
    <title>Carro de Compras</title>
    <!-- Vinculación de la hoja de estilos principal -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/styles.css">
</head>
<body>

<!-- Contenedor principal centrado visualmente -->
<div class="main-container">
    <h1>Carro de Compras</h1>

    <%
        // Validación de requerimiento:
        // Si el carrito está vacío o no existe, se muestra un mensaje de aviso al usuario.
        if (detalleCarro == null || detalleCarro.getItems().isEmpty()) { %>
    <p class="error-message">Lo sentimos no hay productos en el carro de compras</p>

    <% } else { %>
    <!-- Tabla que muestra el detalle de cada producto del carrito -->
    <table>
        <tr>
            <th>ID Producto</th>
            <th>Nombre</th>
            <th>Precio Unitario</th>
            <th>Cantidad</th>
            <th>Subtotal</th>
            <th>IVA (15%)</th>
            <th>Total a Pagar (IVA incluido)</th>
        </tr>

        <%
            // Se recorre la lista de ítems del carrito para construir cada fila de la tabla.
            for (ItemCarro item : detalleCarro.getItems()) { %>
        <tr>
            <!-- Sección de detalle por producto -->
            <td><%=item.getProducto().getIdProducto()%></td>
            <td><%=item.getProducto().getNombre()%></td>
            <td>$<%=df.format(item.getProducto().getPrecio())%></td>
            <td><%=item.getCantidad()%></td>
            <td>$<%=df.format(item.getSubTotal())%></td>
            <td>$<%=df.format(item.getIva())%></td>
            <td>$<%=df.format(item.getTotalConIva())%></td>
        </tr>
        <% } %>

        <!-- Fila de totales generales del carrito -->
        <tr>
            <td colspan="4" style="text-align: right; font-weight: bold;">Totales:</td>
            <td>$<%=df.format(detalleCarro.getTotal())%></td>
            <td>$<%=df.format(detalleCarro.getTotalIva())%></td>
            <td>$<%=df.format(detalleCarro.getTotalConIva())%></td>
        </tr>
    </table>
    <% } %>

    <!-- Sección de navegación: botones que cumplen requerimientos de flujo -->
    <div class="nav-buttons">
        <!-- Botón para seguir comprando  -->
        <a href="<%=request.getContextPath()%>/productos" class="nav-button">SEGUIR COMPRANDO</a>

        <!-- Botón para generar factura en PDF -solo si hay productos en el carrito -->
        <% if (detalleCarro != null && !detalleCarro.getItems().isEmpty()) { %>
        <a href="<%=request.getContextPath()%>/generar-factura" class="nav-button secondary">IMPRIMIR FACTURA</a>
        <% } %>

        <!-- Botón para volver a la página de inicio -->
        <a href="<%=request.getContextPath()%>/index.html" class="nav-button secondary">Volver al Inicio</a>
    </div>
</div>
</body>
</html>

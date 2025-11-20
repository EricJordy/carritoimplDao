package controllers;
/*
 * Autor: Eric Campoverde
 * Fecha y versión: 19/11/2025  Versión: 1.0
 * Descripción: Servlet encargado de generar una factura en formato PDF
 * a partir de los productos almacenados en el carrito de compras.
 */

import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import models.DetalleCarro;
import models.ItemCarro;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

@WebServlet("/generar-factura")
public class FacturaServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        // Se obtiene el carrito de compras guardado en la sesión
        HttpSession session = request.getSession();
        DetalleCarro detalleCarro = (DetalleCarro) session.getAttribute("carro");

        // Si el carrito no existe o está vacío, se redirige a la vista del carro
        if (detalleCarro == null || detalleCarro.getItems().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/ver-carro");
            return;
        }

        // Configuración de la respuesta HTTP para descargar un archivo PDF
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=\"factura_" +
                new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date()) + ".pdf\"");

        try {
            // Se crea el escritor del PDF a partir del output stream de la respuesta
            PdfWriter writer = new PdfWriter(response.getOutputStream());

            // Se crea el documento PDF base
            PdfDocument pdfDoc = new PdfDocument(writer);
            Document document = new Document(pdfDoc);

            // Se definen las fuentes a utilizar en el documento
            PdfFont fontBold = PdfFontFactory.createFont(com.itextpdf.io.font.constants.StandardFonts.HELVETICA_BOLD);
            PdfFont fontNormal = PdfFontFactory.createFont(com.itextpdf.io.font.constants.StandardFonts.HELVETICA);

            // Título principal de la factura
            Paragraph titulo = new Paragraph("FACTURA DE COMPRA")
                    .setFont(fontBold)
                    .setFontSize(18)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setMarginBottom(20);
            document.add(titulo);

            // Fecha y hora de emisión de la factura
            Paragraph fecha = new Paragraph("Fecha: " + new SimpleDateFormat("dd/MM/yyyy HH:mm:ss").format(new Date()))
                    .setFont(fontNormal)
                    .setFontSize(10)
                    .setTextAlignment(TextAlignment.RIGHT)
                    .setMarginBottom(20);
            document.add(fecha);

            // Definición de las columnas de la tabla de detalle de productos
            float[] columnWidths = {2, 3, 2, 2, 2, 2, 3};
            Table table = new Table(UnitValue.createPercentArray(columnWidths));
            table.setWidth(UnitValue.createPercentValue(100));

            // Encabezados de la tabla de productos
            String[] headers = {"ID", "Producto", "Precio Unit.", "Cantidad", "Subtotal", "IVA 15%", "Total"};
            for (String header : headers) {
                table.addHeaderCell(new Cell().add(new Paragraph(header).setFont(fontBold).setFontSize(9)));
            }

            // Se recorren los ítems del carrito y se agregan filas a la tabla
            for (ItemCarro item : detalleCarro.getItems()) {
                table.addCell(new Cell().add(new Paragraph(String.valueOf(item.getProducto().getIdProducto())).setFont(fontNormal).setFontSize(8)));
                table.addCell(new Cell().add(new Paragraph(item.getProducto().getNombre()).setFont(fontNormal).setFontSize(8)));
                table.addCell(new Cell().add(new Paragraph(String.format("$%.2f", item.getProducto().getPrecio())).setFont(fontNormal).setFontSize(8)));
                table.addCell(new Cell().add(new Paragraph(String.valueOf(item.getCantidad())).setFont(fontNormal).setFontSize(8)));
                table.addCell(new Cell().add(new Paragraph(String.format("$%.2f", item.getSubTotal())).setFont(fontNormal).setFontSize(8)));
                table.addCell(new Cell().add(new Paragraph(String.format("$%.2f", item.getIva())).setFont(fontNormal).setFontSize(8)));
                table.addCell(new Cell().add(new Paragraph(String.format("$%.2f", item.getTotalConIva())).setFont(fontNormal).setFontSize(8)));
            }

            // Se agrega la tabla de productos al documento
            document.add(table);

            // Sección de totales (subtotal, IVA y total a pagar)
            Paragraph subtotal = new Paragraph(String.format("Subtotal: $%.2f", detalleCarro.getTotal()))
                    .setFont(fontBold)
                    .setFontSize(11)
                    .setTextAlignment(TextAlignment.RIGHT)
                    .setMarginTop(10);
            document.add(subtotal);

            Paragraph iva = new Paragraph(String.format("IVA (15%%): $%.2f", detalleCarro.getTotalIva()))
                    .setFont(fontBold)
                    .setFontSize(11)
                    .setTextAlignment(TextAlignment.RIGHT);
            document.add(iva);

            Paragraph total = new Paragraph(String.format("TOTAL: $%.2f", detalleCarro.getTotalConIva()))
                    .setFont(fontBold)
                    .setFontSize(13)
                    .setTextAlignment(TextAlignment.RIGHT)
                    .setMarginBottom(20);
            document.add(total);

            // Se cierra el documento (finaliza la escritura del PDF)
            document.close();

        } catch (Exception e) {
            // En caso de error, se registra el stack trace y se envía un error 500 al cliente
            e.printStackTrace();
            response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR, "Error al generar la factura");
        }
    }
}

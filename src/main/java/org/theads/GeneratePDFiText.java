package org.theads;

import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;


public class GeneratePDFiText {

    public void generate() {
        try {
            // 1. Create write and document
            PdfWriter writer = new PdfWriter("document_itext.pdf");
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            // 2. Add title
            document.add(new Paragraph("Emissão de Documento em PDF")
                    .setBold()
                    .setFontSize(16));

            // 3. Add
            document.add(new Paragraph("Este é um exemplo simples de geração de PDF usando iText."));

            // 4. Create table
            float[] colWidths = {150F, 150F};
            Table table = new Table(colWidths);

            table.addCell("Name");
            table.addCell("Alan");
            table.addCell("Date now");
            table.addCell("30/12/2025");

            document.add(table);

            // 5. Close document
            document.close();

            System.out.println("PDF gerado com sucesso usando iText!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

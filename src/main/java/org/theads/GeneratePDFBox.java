package org.theads;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

public class GeneratePDFBox {

    public void generate() {
        try {
            // 1. Create document
            PDDocument document = new PDDocument();

            // 2. Add page
            PDPage page = new PDPage();
            document.addPage(page);

            // 3. Writer content
            PDPageContentStream contentStream = new PDPageContentStream(document, page);
            contentStream.beginText();
            contentStream.setFont(PDType1Font.HELVETICA_BOLD, 14);
            contentStream.newLineAtOffset(100, 700);
            contentStream.showText("Emissão de Documento em PDF");
            contentStream.endText();
            contentStream.close();

            // 4. Save file
            document.save("document_box.pdf");
            document.close();

            System.out.println("PDF gerado com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}

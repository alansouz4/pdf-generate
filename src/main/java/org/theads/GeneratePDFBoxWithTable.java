package org.theads;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

public class GeneratePDFBoxWithTable {

    public void generate() {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                float margin = 50;
                float yStart = 700;
                float rowHeight = 30;
                float tableWidth = page.getMediaBox().getWidth() - 2 * margin;
                float colWidth = tableWidth / 3; // three columns
                int rows = 4; // number of lines
                int cols = 3; // number of columns

                // Draw horizontal lines
                for (int i = 0; i <= rows; i++) {
                    contentStream.moveTo(margin, yStart - i * rowHeight);
                    contentStream.lineTo(margin + tableWidth, yStart - i * rowHeight);
                }

                // Draw vertical lines
                for (int i = 0; i <= cols; i++) {
                    contentStream.moveTo(margin + i * colWidth, yStart);
                    contentStream.lineTo(margin + i * colWidth, yStart - rows * rowHeight);
                }

                contentStream.stroke();

                // Add text to cells
                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);

                // Header
                contentStream.newLineAtOffset(margin + 5, yStart - 20);
                contentStream.showText("Coluna 1");
                contentStream.newLineAtOffset(colWidth, 0);
                contentStream.showText("Coluna 2");
                contentStream.newLineAtOffset(colWidth, 0);
                contentStream.showText("Coluna 3");
                contentStream.endText();

                // Data line
                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                contentStream.newLineAtOffset(margin + 5, yStart - rowHeight - 20);
                contentStream.showText("Valor A1");
                contentStream.newLineAtOffset(colWidth, 0);
                contentStream.showText("Valor A2");
                contentStream.newLineAtOffset(colWidth, 0);
                contentStream.showText("Valor A3");
                contentStream.endText();
            }

            document.save("document_box_table.pdf");
            System.out.println("Tabela gerada com sucesso!");
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}

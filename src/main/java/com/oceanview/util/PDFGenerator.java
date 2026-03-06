package com.oceanview.util;

import com.oceanview.model.Bill;
import com.oceanview.model.Reservation;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

public class PDFGenerator {

    public static byte[] generateBillPDF(Bill bill) {
        try (PDDocument document = new PDDocument()) {
            PDPage page = new PDPage();
            document.addPage(page);

            try (PDPageContentStream contentStream = new PDPageContentStream(document, page)) {
                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA_BOLD, 18);
                contentStream.newLineAtOffset(50, 700);
                contentStream.showText("Ocean View Resort - Invoice");
                contentStream.endText();

                contentStream.beginText();
                contentStream.setFont(PDType1Font.HELVETICA, 12);
                contentStream.newLineAtOffset(50, 650);
                contentStream.showText("Bill ID: " + bill.getBillId());
                contentStream.newLineAtOffset(0, -20);
                contentStream.showText("Date: " + bill.getBillDate());
                contentStream.newLineAtOffset(0, -20);
                contentStream.showText("Total Amount: $" + bill.getTotalAmount());
                contentStream.endText();
                // Add more details as needed
            }

            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            document.save(byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}

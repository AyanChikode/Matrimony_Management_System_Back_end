package com.Matrimony_Management_System_Backend.security;

import java.io.InputStream;
import com.Matrimony_Management_System_Backend.entities.CustomerProfile;
import com.itextpdf.io.font.PdfEncodings;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.io.source.ByteArrayOutputStream;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.geom.Rectangle;
import com.itextpdf.kernel.pdf.canvas.PdfCanvas;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfPage;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.properties.HorizontalAlignment;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;

import org.springframework.stereotype.Service;

@Service
public class PdfGeneratorUtil {

    // 🎨 PURPLE + WHITE COLOR PALETTE
    private static final DeviceRgb PURPLE_DARK = new DeviceRgb(75, 0, 130);      // Deep Purple
    private static final DeviceRgb PURPLE_MEDIUM = new DeviceRgb(128, 0, 255);   // Medium Purple
    private static final DeviceRgb PURPLE_LIGHT = new DeviceRgb(230, 210, 255);  // Light Purple
    private static final DeviceRgb PURPLE_BG = new DeviceRgb(248, 240, 255);     // Very Light Purple BG
    private static final DeviceRgb WHITE = new DeviceRgb(255, 255, 255);         // Pure White
    private static final DeviceRgb TEXT_DARK = new DeviceRgb(30, 30, 30);        // Almost Black
    private static final DeviceRgb TEXT_GRAY = new DeviceRgb(80, 70, 80);        // Muted Gray
    private static final DeviceRgb BORDER_PURPLE = new DeviceRgb(128, 0, 255);   // Purple Border
    private static final DeviceRgb PHOTO_BORDER = new DeviceRgb(75, 0, 130);     // Dark Purple Border
    private static final DeviceRgb LABEL_COLOR = new DeviceRgb(75, 0, 130);      // Purple Label
    private static final DeviceRgb HEADER_BG = new DeviceRgb(240, 230, 255);     // Light Purple Header

    public byte[] generateBiodata(CustomerProfile customer) throws Exception {

        ByteArrayOutputStream out = new ByteArrayOutputStream();
        PdfWriter writer = new PdfWriter(out);
        PdfDocument pdfDoc = new PdfDocument(writer);
        pdfDoc.setDefaultPageSize(PageSize.A4);

        PdfPage page = pdfDoc.addNewPage();
        PdfCanvas canvas = new PdfCanvas(page);
        Rectangle rect = pdfDoc.getDefaultPageSize();

        // 🎨 White Background
        canvas.saveState()
              .setFillColor(WHITE)
              .rectangle(rect)
              .fill()
              .restoreState();

        float margin = 25f;

        // 🖼️ Purple Double Border
        canvas.saveState()
              .setStrokeColor(PURPLE_MEDIUM)
              .setLineWidth(2.5f)
              .rectangle(margin, margin, rect.getWidth() - 2 * margin, rect.getHeight() - 2 * margin)
              .stroke()
              .setStrokeColor(PURPLE_LIGHT)
              .setLineWidth(1f)
              .rectangle(margin + 6, margin + 6, rect.getWidth() - 2 * (margin + 6), rect.getHeight() - 2 * (margin + 6))
              .stroke()
              .restoreState();

        // ✨ Corner Decorations - Purple
        float cSize = 15f;
        float offset = margin + 4;
        canvas.saveState()
              .setFillColor(PURPLE_DARK)
              .rectangle(offset - 2, rect.getHeight() - offset - cSize + 2, cSize, cSize)
              .rectangle(rect.getWidth() - offset - cSize + 2, rect.getHeight() - offset - cSize + 2, cSize, cSize)
              .rectangle(offset - 2, offset - 2, cSize, cSize)
              .rectangle(rect.getWidth() - offset - cSize + 2, offset - 2, cSize, cSize)
              .fill()
              .restoreState();

        // 📄 Document Setup
        Document document = new Document(pdfDoc);
        document.setMargins(50, 50, 45, 50);

        // 🔤 Hindi Font Load
        PdfFont hindiFont = null;
        try {
            InputStream fontStream = getClass()
                    .getClassLoader()
                    .getResourceAsStream("static/fonts/NotoSansDevanagari-Bold.ttf");
            if (fontStream != null) {
                byte[] fontBytes = fontStream.readAllBytes();
                fontStream.close();
                hindiFont = PdfFontFactory.createFont(
                        fontBytes,
                        PdfEncodings.IDENTITY_H,
                        PdfFontFactory.EmbeddingStrategy.PREFER_EMBEDDED
                );
            }
        } catch (Exception ignored) {}

        // ==========================================================
        // HEADER: MATRIMONY BIODATA
        // ==========================================================
        
        Paragraph title = new Paragraph("MATRIMONY BIODATA")
                .setFontSize(24)
                .setBold()
                .setFontColor(PURPLE_DARK)
                .setTextAlignment(TextAlignment.CENTER)
                // .setLetterSpacing(3)
                .setMarginBottom(2);
        document.add(title);

        // Decorative Purple Line
        Table headerLine = new Table(UnitValue.createPercentArray(new float[]{1, 3, 1}))
                .setWidth(UnitValue.createPercentValue(70))
                .setHorizontalAlignment(HorizontalAlignment.CENTER)
                .setBorder(Border.NO_BORDER)
                .setMarginBottom(12);

        Cell leftDot = new Cell().setBorder(Border.NO_BORDER)
                .setTextAlignment(TextAlignment.RIGHT)
                .add(new Paragraph("✦").setFontColor(PURPLE_MEDIUM).setFontSize(12));
        headerLine.addCell(leftDot);

        Cell centerLine = new Cell().setBorder(Border.NO_BORDER)
                .setBorderBottom(new SolidBorder(PURPLE_MEDIUM, 2));
        headerLine.addCell(centerLine);

        Cell rightDot = new Cell().setBorder(Border.NO_BORDER)
                .setTextAlignment(TextAlignment.LEFT)
                .add(new Paragraph("✦").setFontColor(PURPLE_MEDIUM).setFontSize(12));
        headerLine.addCell(rightDot);

        document.add(headerLine);

        // ==========================================================
        // PHOTO SECTION
        // ==========================================================
        
        if (customer.getProfilePhoto() != null && customer.getProfilePhoto().startsWith("data:image")) {
            String base64Image = customer.getProfilePhoto();
            String[] parts = base64Image.split(",");
            byte[] imageBytes = java.util.Base64.getDecoder().decode(parts[1]);
            ImageData imageData = ImageDataFactory.create(imageBytes);
            Image image = new Image(imageData);
            image.setWidth(130);
            image.setHeight(155);
            image.setHorizontalAlignment(HorizontalAlignment.CENTER);
            image.setBorder(new SolidBorder(PHOTO_BORDER, 3));
            // ❌ REMOVED: setBorderRadius() - iText 7.1 doesn't support
            document.add(image);
        } else {
            Paragraph noPhoto = new Paragraph("[ Passport Photo ]")
                    .setFontColor(TEXT_GRAY)
                    .setFontSize(12)
                    .setTextAlignment(TextAlignment.CENTER)
                    .setBackgroundColor(PURPLE_BG)
                    .setPadding(20)
                    .setBorder(new SolidBorder(PURPLE_LIGHT, 2));
            document.add(noPhoto);
        }

        // ==========================================================
        // NAME & TAGLINE
        // ==========================================================
        
        String customerName = (customer.getCustomerName() != null) ? customer.getCustomerName() : "N/A";
        Paragraph namePara = new Paragraph(customerName.toUpperCase())
                .setFontSize(22)
                .setBold()
                .setFontColor(PURPLE_DARK)
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginTop(8)
                .setMarginBottom(2);
        document.add(namePara);

        // Tagline
        String education = val(customer.getEducation());
        String occupation = val(customer.getOccupation());
        String tagline = occupation + " | " + education;
        Paragraph taglinePara = new Paragraph(tagline)
                .setFontSize(12)
                .setFontColor(TEXT_GRAY)
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(10);
        document.add(taglinePara);

        // ==========================================================
        // PERSONAL DETAILS
        // ==========================================================
        
        document.add(sectionHeading("PERSONAL DETAILS"));

        String religion = customer.getReligion_id() != null ? customer.getReligion_id().getReligion_name() : "N/A";
        String caste = "N/A";
        if (customer.getCaste_id() != null)
            caste = customer.getCaste_id().getCaste_name();
        else if (customer.getSubcaste_id() != null)
            caste = customer.getSubcaste_id().getCaste_id().getCaste_name();
        String subCaste = customer.getSubcaste_id() != null ? customer.getSubcaste_id().getSubcaste_Name() : "N/A";

        document.add(buildPurpleInfoTable(new String[][]{
            {"Age", String.valueOf(customer.getAge()) + " Years"},
            {"Gender", customer.getGender()},
            {"Height", customer.getHeight()},
            {"Marital Status", customer.getMaritalStatus()},
            {"Religion", religion},
            {"Caste", caste},
            {"Sub Caste", subCaste}
        }));

        // ==========================================================
        // EDUCATION & CAREER
        // ==========================================================
        
        document.add(sectionHeading("EDUCATION & CAREER"));

        document.add(buildPurpleInfoTable(new String[][]{
            {"Education", education},
            {"Occupation", occupation},
            {"Annual Income", "₹ " + customer.getIncome()}
        }));

        // ==========================================================
        // CONTACT DETAILS
        // ==========================================================
        
        document.add(sectionHeading("CONTACT DETAILS"));

        document.add(buildPurpleInfoTable(new String[][]{
            {"Phone", val(customer.getPhoneNo())},
//            {"Email", val(customer.getEmail())},
            {"City", val(customer.getCity())}
            // ❌ REMOVED: District & State - fields nahi hain CustomerProfile mein
        }));

        // ==========================================================
        // ABOUT ME
        // ==========================================================
        
        document.add(sectionHeading("ABOUT ME"));

        String bio = (customer.getBio() != null && !customer.getBio().isEmpty()) 
                ? customer.getBio() 
                : "No description provided.";
        
        Paragraph bioPara = new Paragraph(bio)
                .setFontSize(11)
                .setFontColor(TEXT_DARK)
                .setTextAlignment(TextAlignment.JUSTIFIED)
                .setMarginBottom(10)
                .setPadding(8)
                .setBackgroundColor(PURPLE_BG)
                .setBorder(new SolidBorder(PURPLE_LIGHT, 1));
        document.add(bioPara);

        // ==========================================================
        // FOOTER
        // ==========================================================
        
        document.add(new Paragraph(" ").setFontSize(8));

        Table footerTable = new Table(UnitValue.createPercentArray(new float[]{1}))
                .setWidth(UnitValue.createPercentValue(100))
                .setBorderTop(new SolidBorder(PURPLE_LIGHT, 1))
                .setMarginTop(5);

        Paragraph footerPara = new Paragraph("Generated by Matrimony Management System")
                .setFontSize(9)
                .setFontColor(TEXT_GRAY)
                .setTextAlignment(TextAlignment.CENTER)
                .setItalic();

        Cell footerCell = new Cell()
                .setBorder(Border.NO_BORDER)
                .setPaddingTop(6)
                .add(footerPara);

        footerTable.addCell(footerCell);
        document.add(footerTable);

        document.close();
        return out.toByteArray();
    }

    // ==========================================================
    // HELPER METHODS
    // ==========================================================

    private String val(String s) {
        return (s != null && !s.isEmpty()) ? s : "N/A";
    }

    // 🆕 PURPLE THEME INFO TABLE
    private Table buildPurpleInfoTable(String[][] rows) {
        Table table = new Table(UnitValue.createPointArray(new float[]{120, 15, 300}))
                .setWidth(UnitValue.createPercentValue(100))
                .setBorder(Border.NO_BORDER)
                .setMarginBottom(1);

        for (String[] row : rows) {
            String key = (row[0] != null) ? row[0] : "N/A";
            String value = (row[1] != null) ? row[1] : "N/A";

            // Key Cell - Purple, Bold
            Cell keyCell = new Cell()
                    .setBorder(Border.NO_BORDER)
                    .setPaddingTop(2.5f)
                    .setPaddingBottom(2.5f)
                    .add(new Paragraph(key)
                            .setFontSize(11)
                            .setBold()
                            .setFontColor(LABEL_COLOR));

            // Colon Cell
            Cell colonCell = new Cell()
                    .setBorder(Border.NO_BORDER)
                    .setPaddingTop(2.5f)
                    .setPaddingBottom(2.5f)
                    .add(new Paragraph(":")
                            .setFontSize(11)
                            .setFontColor(PURPLE_MEDIUM));

            // Value Cell - Dark
            Cell valueCell = new Cell()
                    .setBorder(Border.NO_BORDER)
                    .setPaddingTop(2.5f)
                    .setPaddingBottom(2.5f)
                    .add(new Paragraph(value)
                            .setFontSize(11)
                            .setFontColor(TEXT_DARK));

            table.addCell(keyCell);
            table.addCell(colonCell);
            table.addCell(valueCell);
        }

        return table;
    }

    // 🆕 SECTION HEADING - Purple Theme
    private Paragraph sectionHeading(String text) {
        Paragraph heading = new Paragraph(text)
                .setFontSize(13)
                .setBold()
                .setFontColor(PURPLE_DARK)
                .setMarginTop(8)
                .setMarginBottom(3);
        return heading;
    }
}
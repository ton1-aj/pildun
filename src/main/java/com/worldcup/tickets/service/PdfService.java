package com.worldcup.tickets.service;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.kernel.pdf.canvas.draw.SolidLine;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.properties.HorizontalAlignment;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import com.worldcup.tickets.model.Match;
import com.worldcup.tickets.model.Order;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

@Service
public class PdfService {

    // Warna tema World Cup
    private static final DeviceRgb GREEN       = new DeviceRgb(0, 168, 107);
    private static final DeviceRgb GREEN_DARK  = new DeviceRgb(0, 61, 36);
    private static final DeviceRgb GOLD        = new DeviceRgb(240, 165, 0);
    private static final DeviceRgb NAVY        = new DeviceRgb(17, 24, 39);
    private static final DeviceRgb LIGHT_GRAY  = new DeviceRgb(243, 244, 246);
    private static final DeviceRgb MID_GRAY    = new DeviceRgb(156, 163, 175);
    private static final DeviceRgb WHITE       = new DeviceRgb(255, 255, 255);

    public byte[] generateTicketPdf(Order order, Match match) throws IOException {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();

        PdfWriter writer   = new PdfWriter(baos);
        PdfDocument pdf    = new PdfDocument(writer);
        Document document  = new Document(pdf, PageSize.A4);
        document.setMargins(0, 0, 0, 0);

        PdfFont fontBold    = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
        PdfFont fontRegular = PdfFontFactory.createFont(StandardFonts.HELVETICA);

        // ── HEADER ──────────────────────────────────────────────
        Table header = new Table(UnitValue.createPercentArray(new float[]{1}))
                .setWidth(UnitValue.createPercentValue(100))
                .setBackgroundColor(GREEN_DARK)
                .setBorder(Border.NO_BORDER);

        Cell headerCell = new Cell()
                .setBorder(Border.NO_BORDER)
                .setPadding(32)
                .setTextAlignment(TextAlignment.CENTER);

        headerCell.add(new Paragraph("FIFA WORLD CUP 2026")
                .setFont(fontBold)
                .setFontSize(26)
                .setFontColor(GOLD)
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(4));

        headerCell.add(new Paragraph("TIKET RESMI / OFFICIAL TICKET")
                .setFont(fontRegular)
                .setFontSize(11)
                .setFontColor(WHITE)
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(2));

        headerCell.add(new Paragraph("USA  •  Canada  •  Mexico  •  11 Juni – 19 Juli 2026")
                .setFont(fontRegular)
                .setFontSize(9)
                .setFontColor(MID_GRAY)
                .setTextAlignment(TextAlignment.CENTER));

        header.addCell(headerCell);
        document.add(header);

        // ── GOLD STRIPE ──────────────────────────────────────────
        Table stripe = new Table(UnitValue.createPercentArray(new float[]{1}))
                .setWidth(UnitValue.createPercentValue(100))
                .setBackgroundColor(GOLD)
                .setBorder(Border.NO_BORDER);
        stripe.addCell(new Cell()
                .setHeight(5)
                .setBorder(Border.NO_BORDER));
        document.add(stripe);

        // ── MATCH SECTION ────────────────────────────────────────
        Table matchBg = new Table(UnitValue.createPercentArray(new float[]{1}))
                .setWidth(UnitValue.createPercentValue(100))
                .setBackgroundColor(NAVY)
                .setBorder(Border.NO_BORDER);

        Cell matchCell = new Cell()
                .setBorder(Border.NO_BORDER)
                .setPaddingTop(28)
                .setPaddingBottom(28)
                .setPaddingLeft(40)
                .setPaddingRight(40)
                .setTextAlignment(TextAlignment.CENTER);

        // Stage badge
        String stageLine = match.getGroup() != null
                ? match.getStage() + "  •  " + match.getGroup()
                : match.getStage();
        matchCell.add(new Paragraph(stageLine.toUpperCase())
                .setFont(fontBold)
                .setFontSize(9)
                .setFontColor(GOLD)
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(16));

        // Teams row
        Table teamsTable = new Table(UnitValue.createPercentArray(new float[]{2, 1, 2}))
                .setWidth(UnitValue.createPercentValue(80))
                .setHorizontalAlignment(HorizontalAlignment.CENTER)
                .setBorder(Border.NO_BORDER);

        // Home team
        Cell homeCell = new Cell()
                .setBorder(Border.NO_BORDER)
                .setTextAlignment(TextAlignment.CENTER);
        homeCell.add(new Paragraph(match.getHomeTeam().toUpperCase())
                .setFont(fontBold)
                .setFontSize(20)
                .setFontColor(WHITE)
                .setTextAlignment(TextAlignment.CENTER));
        teamsTable.addCell(homeCell);

        // VS
        Cell vsCell = new Cell()
                .setBorder(Border.NO_BORDER)
                .setTextAlignment(TextAlignment.CENTER);
        vsCell.add(new Paragraph("VS")
                .setFont(fontBold)
                .setFontSize(18)
                .setFontColor(GOLD)
                .setTextAlignment(TextAlignment.CENTER));
        teamsTable.addCell(vsCell);

        // Away team
        Cell awayCell = new Cell()
                .setBorder(Border.NO_BORDER)
                .setTextAlignment(TextAlignment.CENTER);
        awayCell.add(new Paragraph(match.getAwayTeam().toUpperCase())
                .setFont(fontBold)
                .setFontSize(20)
                .setFontColor(WHITE)
                .setTextAlignment(TextAlignment.CENTER));
        teamsTable.addCell(awayCell);

        matchCell.add(teamsTable);

        // Date & venue
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy  •  HH:mm", new Locale("id", "ID"));
        matchCell.add(new Paragraph(match.getMatchDate().format(formatter) + " WIB")
                .setFont(fontRegular)
                .setFontSize(10)
                .setFontColor(MID_GRAY)
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginTop(14)
                .setMarginBottom(4));

        matchCell.add(new Paragraph(match.getStadium() + "  •  " + match.getCity() + ", " + match.getCountry())
                .setFont(fontBold)
                .setFontSize(11)
                .setFontColor(WHITE)
                .setTextAlignment(TextAlignment.CENTER));

        matchBg.addCell(matchCell);
        document.add(matchBg);

        // ── GREEN STRIPE ─────────────────────────────────────────
        Table greenStripe = new Table(UnitValue.createPercentArray(new float[]{1}))
                .setWidth(UnitValue.createPercentValue(100))
                .setBackgroundColor(GREEN)
                .setBorder(Border.NO_BORDER);
        greenStripe.addCell(new Cell().setHeight(5).setBorder(Border.NO_BORDER));
        document.add(greenStripe);

        // ── TICKET DETAIL & BUYER INFO ───────────────────────────
        Table bodyTable = new Table(UnitValue.createPercentArray(new float[]{1, 1}))
                .setWidth(UnitValue.createPercentValue(100))
                .setBorder(Border.NO_BORDER)
                .setBackgroundColor(WHITE);

        // --- Left: ticket details ---
        Cell leftCell = new Cell()
                .setBorder(Border.NO_BORDER)
                .setBorderRight(new SolidBorder(LIGHT_GRAY, 1))
                .setPadding(32);

        leftCell.add(new Paragraph("DETAIL TIKET")
                .setFont(fontBold)
                .setFontSize(10)
                .setFontColor(GREEN)
                .setMarginBottom(14));

        addDetailRow(leftCell, fontBold, fontRegular, "Kode Pesanan", order.getOrderId());
        addDetailRow(leftCell, fontBold, fontRegular, "Kategori", order.getCategoryName());
        addDetailRow(leftCell, fontBold, fontRegular, "Zona", getCategoryZone(order.getCategoryName()));
        addDetailRow(leftCell, fontBold, fontRegular, "Jumlah Tiket", order.getQuantity() + " tiket");

        // Total price — highlighted
        leftCell.add(new Paragraph()
                .add(new Text("Total Pembayaran\n").setFont(fontRegular).setFontSize(9).setFontColor(MID_GRAY))
                .add(new Text("$" + String.format("%,.0f", order.getTotalPrice()))
                        .setFont(fontBold).setFontSize(22).setFontColor(GREEN))
                .setMarginTop(16)
                .setMarginBottom(0));

        bodyTable.addCell(leftCell);

        // --- Right: buyer info ---
        Cell rightCell = new Cell()
                .setBorder(Border.NO_BORDER)
                .setPadding(32);

        rightCell.add(new Paragraph("DATA PEMBELI")
                .setFont(fontBold)
                .setFontSize(10)
                .setFontColor(GREEN)
                .setMarginBottom(14));

        addDetailRow(rightCell, fontBold, fontRegular, "Nama Lengkap", order.getFullName());
        addDetailRow(rightCell, fontBold, fontRegular, "Email", order.getEmail());
        addDetailRow(rightCell, fontBold, fontRegular, "No. Identitas", order.getIdNumber());
        addDetailRow(rightCell, fontBold, fontRegular, "No. Telepon", order.getPhone());
        addDetailRow(rightCell, fontBold, fontRegular, "Status", "CONFIRMED");

        bodyTable.addCell(rightCell);
        document.add(bodyTable);

        // ── BARCODE-STYLE ORDER ID STRIP ─────────────────────────
        Table barcodeStrip = new Table(UnitValue.createPercentArray(new float[]{1}))
                .setWidth(UnitValue.createPercentValue(100))
                .setBackgroundColor(LIGHT_GRAY)
                .setBorder(Border.NO_BORDER);

        Cell barcodeCell = new Cell()
                .setBorder(Border.NO_BORDER)
                .setPadding(20)
                .setTextAlignment(TextAlignment.CENTER);

        barcodeCell.add(new Paragraph("KODE UNIK TIKET")
                .setFont(fontRegular)
                .setFontSize(8)
                .setFontColor(MID_GRAY)
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(6));

        // Spasi antar karakter kode pesanan dibuat manual
        String spacedOrderId = String.join(" ", order.getOrderId().split(""));
        barcodeCell.add(new Paragraph(spacedOrderId)
                .setFont(fontBold)
                .setFontSize(22)
                .setFontColor(NAVY)
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(6));

        barcodeCell.add(new Paragraph("Tunjukkan kode ini kepada petugas di pintu masuk stadion")
                .setFont(fontRegular)
                .setFontSize(9)
                .setFontColor(MID_GRAY)
                .setTextAlignment(TextAlignment.CENTER));

        barcodeStrip.addCell(barcodeCell);
        document.add(barcodeStrip);

        // ── FOOTER ───────────────────────────────────────────────
        Table footer = new Table(UnitValue.createPercentArray(new float[]{1}))
                .setWidth(UnitValue.createPercentValue(100))
                .setBackgroundColor(GREEN_DARK)
                .setBorder(Border.NO_BORDER);

        Cell footerCell = new Cell()
                .setBorder(Border.NO_BORDER)
                .setPadding(18)
                .setTextAlignment(TextAlignment.CENTER);

        footerCell.add(new Paragraph("FIFA World Cup 2026™  •  Tiket Resmi  •  Tidak dapat dipindahtangankan")
                .setFont(fontRegular)
                .setFontSize(8)
                .setFontColor(MID_GRAY)
                .setTextAlignment(TextAlignment.CENTER)
                .setMarginBottom(4));

        footerCell.add(new Paragraph("© 2026 FIFA. Semua hak dilindungi. Harga dalam USD.")
                .setFont(fontRegular)
                .setFontSize(8)
                .setFontColor(MID_GRAY)
                .setTextAlignment(TextAlignment.CENTER));

        footer.addCell(footerCell);
        document.add(footer);

        document.close();
        return baos.toByteArray();
    }

    private void addDetailRow(Cell cell, PdfFont fontBold, PdfFont fontRegular,
                               String label, String value) {
        cell.add(new Paragraph()
                .add(new Text(label + "\n").setFont(fontRegular).setFontSize(8).setFontColor(MID_GRAY))
                .add(new Text(value).setFont(fontBold).setFontSize(12).setFontColor(NAVY))
                .setMarginBottom(12));
    }

    private String getCategoryZone(String categoryName) {
        if (categoryName == null) return "-";
        return switch (categoryName) {
            case "Category 1"       -> "Zone A";
            case "Category 2"       -> "Zone B";
            case "Category 3"       -> "Zone C";
            case "VIP Hospitality"  -> "VIP Zone";
            default                 -> "-";
        };
    }
}

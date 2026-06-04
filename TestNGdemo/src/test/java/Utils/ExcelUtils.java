package Utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;

public class ExcelUtils {

    private static final String FILE_PATH = "TestResults1.xlsx";
    private static Workbook workbook;
    private static Sheet sheet;

    // Initialize workbook fresh for each run
    static {
        workbook = new XSSFWorkbook();
        sheet = workbook.createSheet("Results");

        // Create header row
        Row header = sheet.createRow(0);
        CellStyle headerStyle = workbook.createCellStyle();
        Font headerFont = workbook.createFont();
        headerFont.setBold(true);
        headerStyle.setFont(headerFont);

        Cell cell0 = header.createCell(0);
        cell0.setCellValue("Test Name");
        cell0.setCellStyle(headerStyle);

        Cell cell1 = header.createCell(1);
        cell1.setCellValue("Expected Output");
        cell1.setCellStyle(headerStyle);

        Cell cell2 = header.createCell(2);
        cell2.setCellValue("Actual Output");
        cell2.setCellStyle(headerStyle);

        Cell cell3 = header.createCell(3);
        cell3.setCellValue("Status");
        cell3.setCellStyle(headerStyle);

        // Set initial column widths
        sheet.setColumnWidth(0, 8000);   // Test Name
        sheet.setColumnWidth(1, 12000);  // Expected Output
        sheet.setColumnWidth(2, 15000);  // Actual Output
        sheet.setColumnWidth(3, 4000);   // Status
    }

    // ✅ UPDATED METHOD (MATCHES YOUR TESTS)
    public static synchronized void writeResult(
            String testName,
            String expectedOutput,
            String actualOutput,
            String status) {

        try {
            int rowCount = sheet.getLastRowNum() + 1;
            Row row = sheet.createRow(rowCount);

            row.createCell(0).setCellValue(testName);
            row.createCell(1).setCellValue(expectedOutput);
            row.createCell(2).setCellValue(actualOutput);

            Cell statusCell = row.createCell(3);
            statusCell.setCellValue(status);

            // Status color styling
            CellStyle style = workbook.createCellStyle();
            Font font = workbook.createFont();

            if ("PASS".equalsIgnoreCase(status)) {
                font.setColor(IndexedColors.GREEN.getIndex());
            } else {
                font.setColor(IndexedColors.RED.getIndex());
            }

            font.setBold(true);
            style.setFont(font);
            statusCell.setCellStyle(style);

            // Auto-size columns
            sheet.autoSizeColumn(0);
            sheet.autoSizeColumn(1);
            sheet.autoSizeColumn(2);
            sheet.autoSizeColumn(3);

            // Overwrite file for current run
            try (FileOutputStream fos = new FileOutputStream(FILE_PATH)) {
                workbook.write(fos);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Close workbook at the end of suite
    public static void closeWorkbook() {
        try {
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
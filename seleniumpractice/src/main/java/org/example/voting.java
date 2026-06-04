package org.example;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

public class voting {

    public static void main(String[] args) throws IOException {

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Voters");

        // Header Row
        Row header = sheet.createRow(0);
        header.createCell(0).setCellValue("ID");
        header.createCell(1).setCellValue("Name");
        header.createCell(2).setCellValue("Age");
        header.createCell(3).setCellValue("Eligibility");

        // Sample Data
        Object[][] data = {
                {1, "Arun", 22},
                {2, "Meena", 17},
                {3, "Rahul", 35},
                {4, "Priya", 16}
        };

        int rowCount = 1;

        for (Object[] person : data) {
            Row row = sheet.createRow(rowCount++);

            row.createCell(0).setCellValue((int) person[0]);
            row.createCell(1).setCellValue((String) person[1]);

            int age = (int) person[2];
            row.createCell(2).setCellValue(age);

            // Voting Eligibility Logic
            if (age >= 18) {
                row.createCell(3).setCellValue("Eligible");
            } else {
                row.createCell(3).setCellValue("Not Eligible");
            }
        }

        FileOutputStream fos = new FileOutputStream("VotingDetails.xlsx");
        workbook.write(fos);

        workbook.close();
        fos.close();

        System.out.println("Excel file created successfully!");
    }
}
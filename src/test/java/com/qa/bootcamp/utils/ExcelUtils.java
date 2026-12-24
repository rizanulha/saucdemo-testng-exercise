package com.qa.bootcamp.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.IOException;

public class ExcelUtils {

    public static Object[][] getTestData(String filePath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(filePath);
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet sheet = workbook.getSheet(sheetName);
            int rowCount = sheet.getLastRowNum();          // jumlah baris data (header index 0 gak keitung)
            int colCount = sheet.getRow(0).getLastCellNum(); // jumlah kolom dari header

            Object[][] data = new Object[rowCount][colCount];
            DataFormatter formatter = new DataFormatter(); // aman buat baca semua tipe cell jadi String

            // Loop mulai dari i = 1 (karena baris 0 itu header)
            for (int i = 1; i <= rowCount; i++) {
                Row row = sheet.getRow(i);
                for (int j = 0; j < colCount; j++) {
                    Cell cell = (row == null) ? null : row.getCell(j);
                    data[i - 1][j] = (cell == null) ? "" : formatter.formatCellValue(cell).trim();
                }
            }
            return data;

        } catch (IOException e) {
            throw new RuntimeException("Gagal baca file Excel: " + filePath, e);
        }
    }
}
package com.zigwheels.utils;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public final class ExcelDataReader {
    private static final DataFormatter FORMATTER = new DataFormatter();

    private ExcelDataReader() {}

    public static Object[][] readRows(String filePath, String sheetName, int expectedColumns) {
        Path path = Path.of(filePath);
        if (!Files.isRegularFile(path)) {
            throw new IllegalArgumentException("Excel test-data file not found: " + path.toAbsolutePath());
        }

        List<Object[]> rows = new ArrayList<>();
        try (InputStream input = Files.newInputStream(path);
             Workbook workbook = WorkbookFactory.create(input)) {
            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException("Worksheet '" + sheetName + "' was not found in " + filePath);
            }

            for (int rowIndex = 1; rowIndex <= sheet.getLastRowNum(); rowIndex++) {
                Row row = sheet.getRow(rowIndex);
                if (row == null) {
                    continue;
                }

                String[] values = new String[expectedColumns];
                boolean hasValue = false;
                for (int columnIndex = 0; columnIndex < expectedColumns; columnIndex++) {
                    values[columnIndex] = FORMATTER.formatCellValue(row.getCell(columnIndex)).trim();
                    hasValue |= !values[columnIndex].isBlank();
                }

                if (hasValue) {
                    for (int columnIndex = 0; columnIndex < expectedColumns; columnIndex++) {
                        if (values[columnIndex].isBlank()) {
                            throw new IllegalArgumentException(
                                    "Blank value at worksheet row " + (rowIndex + 1)
                                            + ", column " + (columnIndex + 1));
                        }
                    }
                    rows.add(values);
                }
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to read Excel test data: " + filePath, exception);
        }

        if (rows.isEmpty()) {
            throw new IllegalArgumentException("No data rows found in worksheet '" + sheetName + "'");
        }
        return rows.toArray(Object[][]::new);
    }
}

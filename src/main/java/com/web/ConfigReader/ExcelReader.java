package com.web.ConfigReader;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelReader {

    public static void ReadExcel(){

            try {
                FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/TestData.xlsx");
                Workbook workbook = new XSSFWorkbook(fis);
                Sheet sheet = workbook.getSheet("Sheet1");
                int rowCount = sheet.getLastRowNum();

                for (int i = 0; i <= rowCount; i++) {
                    Row row = sheet.getRow(i);

                    if (row != null) {
                        for (int j = 0; j < row.getLastCellNum(); j++) {
                            Cell cell = row.getCell(j);
                            System.out.print(cell + "\t");
                        }
                        System.out.println();
                    }
                }

                workbook.close();
                fis.close();

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    public static String getCellValueByColumnName(
            String filePath,
            String sheetName,
            int rowNumber,
            String columnName) throws Exception {

        FileInputStream fis = new FileInputStream(filePath);
        Workbook workbook = new XSSFWorkbook(fis);
        Sheet sheet = workbook.getSheet(sheetName);

        Row headerRow = sheet.getRow(0);
        int columnIndex = -1;

        for (Cell cell : headerRow) {
            if (cell.getStringCellValue().equalsIgnoreCase(columnName)) {
                columnIndex = cell.getColumnIndex();
                break;
            }
        }

        String value = sheet.getRow(rowNumber)
                .getCell(columnIndex)
                .toString();

        workbook.close();
        return value;
    }

    }


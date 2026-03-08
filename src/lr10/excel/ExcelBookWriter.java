package lr10.excel;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.io.IOException;

public class ExcelBookWriter {
    private static final String FILE_PATH = "src/lr10/excel/books.xlsx";

    public static void main(String[] args) {
        try (XSSFWorkbook workbook = new XSSFWorkbook();
             FileOutputStream outputStream = new FileOutputStream(FILE_PATH)) {

            XSSFSheet sheet = workbook.createSheet("Книги");

            var header = sheet.createRow(0);
            header.createCell(0).setCellValue("Название");
            header.createCell(1).setCellValue("Автор");
            header.createCell(2).setCellValue("Год");

            var row1 = sheet.createRow(1);
            row1.createCell(0).setCellValue("Война и мир");
            row1.createCell(1).setCellValue("Лев Толстой");
            row1.createCell(2).setCellValue(1869);

            var row2 = sheet.createRow(2);
            row2.createCell(0).setCellValue("Мастер и Маргарита");
            row2.createCell(1).setCellValue("Михаил Булгаков");
            row2.createCell(2).setCellValue(1967);

            var row3 = sheet.createRow(3);
            row3.createCell(0).setCellValue("Преступление и наказание");
            row3.createCell(1).setCellValue("Федор Достоевский");
            row3.createCell(2).setCellValue(1866);

            sheet.autoSizeColumn(0);
            sheet.autoSizeColumn(1);
            sheet.autoSizeColumn(2);

            workbook.write(outputStream);
            System.out.println("Excel-файл успешно создан: " + FILE_PATH);

        } catch (IOException e) {
            System.out.println("Ошибка при записи Excel-файла: " + e.getMessage());
            System.out.println("Убедитесь, что папка существует и файл не открыт в Excel.");
        }
    }
}

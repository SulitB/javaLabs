package lr10.excel;

import org.apache.poi.openxml4j.exceptions.OLE2NotOfficeXmlFileException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

public class ExcelBookReader {
    private static final String FILE_PATH = "src/lr10/excel/books.xlsx";
    private static final String SHEET_NAME = "Книги";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean repeat;

        do {
            repeat = false;
            try {
                readExcelFile(FILE_PATH, SHEET_NAME);
            } catch (IOException e) {
                System.out.println("Ошибка ввода-вывода: " + e.getMessage());
                System.out.println("Проверьте существование файла и права доступа.");
                repeat = askRepeat(scanner);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка: " + e.getMessage());
                repeat = askRepeat(scanner);
            } catch (OLE2NotOfficeXmlFileException e) {
                System.out.println("Неверный формат файла. Ожидался файл .xlsx");
                repeat = askRepeat(scanner);
            } catch (Exception e) {
                System.out.println("Непредвиденная ошибка: " + e.getMessage());
                repeat = askRepeat(scanner);
            }
        } while (repeat);

        scanner.close();
    }

    public static void readExcelFile(String filePath, String sheetName) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new IllegalArgumentException("Файл не найден: " + filePath);
        }

        if (!filePath.endsWith(".xlsx")) {
            throw new IllegalArgumentException("Нужно указать файл формата .xlsx");
        }

        try (FileInputStream inputStream = new FileInputStream(file);
             XSSFWorkbook workbook = new XSSFWorkbook(inputStream)) {

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException("Лист '" + sheetName + "' отсутствует в книге.");
            }

            for (Row row : sheet) {
                for (Cell cell : row) {
                    System.out.print(cell.toString() + "\t");
                }
                System.out.println();
            }
        }
    }

    private static boolean askRepeat(Scanner scanner) {
        System.out.print("Исправьте проблему и введите 'да' для повторного запуска: ");
        String answer = scanner.nextLine();
        return "да".equalsIgnoreCase(answer);
    }
}

package lr10.json;

import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;

import java.io.FileReader;
import java.io.FileWriter;
import java.util.Iterator;
import java.util.Scanner;

public class JsonBookManager {
    private static final String FILE_PATH = "src/lr10/json/books.json";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, "UTF-8");

        while (true) {
            System.out.println("\n=== JSON менеджер книг ===");
            System.out.println("1. Показать все книги");
            System.out.println("2. Найти по автору");
            System.out.println("3. Добавить книгу");
            System.out.println("4. Удалить книгу по названию");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        printAllBooks();
                        break;
                    case "2":
                        System.out.print("Введите автора: ");
                        findBooksByAuthor(scanner.nextLine());
                        break;
                    case "3":
                        addBookInteractive(scanner);
                        break;
                    case "4":
                        System.out.print("Введите название книги: ");
                        boolean removed = removeBookByTitle(scanner.nextLine());
                        System.out.println(removed ? "Книга удалена." : "Книга не найдена.");
                        break;
                    case "0":
                        System.out.println("Завершение программы.");
                        return;
                    default:
                        System.out.println("Некорректный пункт меню.");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
        }
    }

    private static JSONObject readRootObject() throws Exception {
        JSONParser parser = new JSONParser();
        return (JSONObject) parser.parse(new FileReader(FILE_PATH));
    }

    private static void saveRootObject(JSONObject root) throws Exception {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            writer.write(root.toJSONString());
            writer.flush();
        }
    }

    private static void printAllBooks() throws Exception {
        JSONObject root = readRootObject();
        JSONArray books = (JSONArray) root.get("books");

        for (Object obj : books) {
            JSONObject book = (JSONObject) obj;
            printBook(book);
        }
    }

    private static void findBooksByAuthor(String authorToFind) throws Exception {
        JSONObject root = readRootObject();
        JSONArray books = (JSONArray) root.get("books");

        boolean found = false;
        for (Object obj : books) {
            JSONObject book = (JSONObject) obj;
            String author = String.valueOf(book.get("author"));
            if (author.equalsIgnoreCase(authorToFind)) {
                printBook(book);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Книги этого автора не найдены.");
        }
    }

    private static void addBookInteractive(Scanner scanner) throws Exception {
        System.out.print("Введите название: ");
        String title = scanner.nextLine();
        System.out.print("Введите автора: ");
        String author = scanner.nextLine();
        System.out.print("Введите год: ");
        long year = Long.parseLong(scanner.nextLine());

        JSONObject root = readRootObject();
        JSONArray books = (JSONArray) root.get("books");

        JSONObject newBook = new JSONObject();
        newBook.put("title", title);
        newBook.put("author", author);
        newBook.put("year", year);

        books.add(newBook);
        saveRootObject(root);
        System.out.println("Книга добавлена в JSON.");
    }

    private static boolean removeBookByTitle(String titleToRemove) throws Exception {
        JSONObject root = readRootObject();
        JSONArray books = (JSONArray) root.get("books");
        Iterator<?> iterator = books.iterator();

        while (iterator.hasNext()) {
            JSONObject book = (JSONObject) iterator.next();
            String title = String.valueOf(book.get("title"));
            if (title.equalsIgnoreCase(titleToRemove)) {
                iterator.remove();
                saveRootObject(root);
                return true;
            }
        }
        return false;
    }

    private static void printBook(JSONObject book) {
        System.out.println("Название: " + book.get("title"));
        System.out.println("Автор: " + book.get("author"));
        System.out.println("Год: " + book.get("year"));
        System.out.println();
    }
}

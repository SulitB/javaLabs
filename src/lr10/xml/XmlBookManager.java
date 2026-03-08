package lr10.xml;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class XmlBookManager {
    private static final String FILE_PATH = "src/lr10/xml/books.xml";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in, "UTF-8");

        while (true) {
            System.out.println("\n=== XML менеджер книг ===");
            System.out.println("1. Показать все книги");
            System.out.println("2. Добавить книгу");
            System.out.println("3. Найти книги по автору");
            System.out.println("4. Найти книги по году");
            System.out.println("5. Удалить книгу по названию");
            System.out.println("0. Выход");
            System.out.print("Выберите пункт: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1":
                        printAllBooks();
                        break;
                    case "2":
                        addBookInteractive(scanner);
                        break;
                    case "3":
                        System.out.print("Введите автора: ");
                        String author = scanner.nextLine();
                        findBooksByAuthor(author).forEach(System.out::println);
                        break;
                    case "4":
                        System.out.print("Введите год: ");
                        int year = Integer.parseInt(scanner.nextLine());
                        findBooksByYear(year).forEach(System.out::println);
                        break;
                    case "5":
                        System.out.print("Введите название книги для удаления: ");
                        String title = scanner.nextLine();
                        boolean removed = removeBookByTitle(title);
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

    public static void printAllBooks() throws Exception {
        Document doc = loadDocument();
        NodeList books = doc.getElementsByTagName("book");

        if (books.getLength() == 0) {
            System.out.println("Книг нет.");
            return;
        }

        for (int i = 0; i < books.getLength(); i++) {
            Element book = (Element) books.item(i);
            System.out.println(readBookFromElement(book));
        }
    }

    public static void addBookInteractive(Scanner scanner) throws Exception {
        System.out.print("Введите название: ");
        String title = scanner.nextLine();
        System.out.print("Введите автора: ");
        String author = scanner.nextLine();
        System.out.print("Введите год: ");
        int year = Integer.parseInt(scanner.nextLine());

        addBook(new BookData(title, author, year));
        System.out.println("Книга добавлена в XML.");
    }

    public static void addBook(BookData bookData) throws Exception {
        Document doc = loadDocument();
        Element root = doc.getDocumentElement();

        Element book = doc.createElement("book");

        Element title = doc.createElement("title");
        title.setTextContent(bookData.title);
        book.appendChild(title);

        Element author = doc.createElement("author");
        author.setTextContent(bookData.author);
        book.appendChild(author);

        Element year = doc.createElement("year");
        year.setTextContent(String.valueOf(bookData.year));
        book.appendChild(year);

        root.appendChild(book);
        saveDocument(doc);
    }

    public static List<BookData> findBooksByAuthor(String authorToFind) throws Exception {
        Document doc = loadDocument();
        NodeList books = doc.getElementsByTagName("book");
        List<BookData> result = new ArrayList<>();

        for (int i = 0; i < books.getLength(); i++) {
            Element book = (Element) books.item(i);
            String author = book.getElementsByTagName("author").item(0).getTextContent();
            if (author.equalsIgnoreCase(authorToFind)) {
                result.add(readBookFromElement(book));
            }
        }
        return result;
    }

    public static List<BookData> findBooksByYear(int yearToFind) throws Exception {
        Document doc = loadDocument();
        NodeList books = doc.getElementsByTagName("book");
        List<BookData> result = new ArrayList<>();

        for (int i = 0; i < books.getLength(); i++) {
            Element book = (Element) books.item(i);
            int year = Integer.parseInt(book.getElementsByTagName("year").item(0).getTextContent());
            if (year == yearToFind) {
                result.add(readBookFromElement(book));
            }
        }
        return result;
    }

    public static boolean removeBookByTitle(String titleToRemove) throws Exception {
        Document doc = loadDocument();
        NodeList books = doc.getElementsByTagName("book");

        for (int i = 0; i < books.getLength(); i++) {
            Element book = (Element) books.item(i);
            String title = book.getElementsByTagName("title").item(0).getTextContent();
            if (title.equalsIgnoreCase(titleToRemove)) {
                Node parent = book.getParentNode();
                parent.removeChild(book);
                saveDocument(doc);
                return true;
            }
        }
        return false;
    }

    private static Document loadDocument() throws Exception {
        File file = new File(FILE_PATH);
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        return builder.parse(file);
    }

    private static void saveDocument(Document doc) throws Exception {
        Transformer transformer = TransformerFactory.newInstance().newTransformer();
        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "4");
        DOMSource source = new DOMSource(doc);
        StreamResult result = new StreamResult(new File(FILE_PATH));
        transformer.transform(source, result);
    }

    private static BookData readBookFromElement(Element book) {
        String title = book.getElementsByTagName("title").item(0).getTextContent();
        String author = book.getElementsByTagName("author").item(0).getTextContent();
        int year = Integer.parseInt(book.getElementsByTagName("year").item(0).getTextContent());
        return new BookData(title, author, year);
    }

    private static class BookData {
        private final String title;
        private final String author;
        private final int year;

        public BookData(String title, String author, int year) {
            this.title = title;
            this.author = author;
            this.year = year;
        }

        @Override
        public String toString() {
            return "Название: " + title + ", автор: " + author + ", год: " + year;
        }
    }
}

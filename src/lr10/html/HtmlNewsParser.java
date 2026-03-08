package lr10.html;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class HtmlNewsParser {
    private static final String URL = "http://fat.urfu.ru/index.html";
    private static final String OUTPUT_FILE = "src/lr10/html/news.txt";
    private static final int MAX_RETRIES = 3;

    public static void main(String[] args) {
        try {
            Document document = loadDocumentWithRetry(URL, MAX_RETRIES);
            parseAndSaveNews(document);
        } catch (IOException e) {
            System.out.println("Не удалось получить HTML-код страницы.");
            System.out.println("Причина: " + e.getMessage());
            System.out.println("Проверьте интернет-соединение, адрес сайта и повторите запуск программы.");
        }
    }

    private static Document loadDocumentWithRetry(String url, int maxRetries) throws IOException {
        IOException lastException = null;

        for (int attempt = 1; attempt <= maxRetries; attempt++) {
            try {
                System.out.println("Попытка подключения №" + attempt);
                return Jsoup.connect(url)
                        .userAgent("Mozilla/5.0")
                        .timeout(10000)
                        .get();
            } catch (IOException e) {
                lastException = e;
                System.out.println("Ошибка подключения: " + e.getMessage());
                if (attempt < maxRetries) {
                    System.out.println("Повторная попытка...");
                }
            }
        }

        throw lastException;
    }

    private static void parseAndSaveNews(Document document) throws IOException {
        Elements newsItems = document.select(".blocktitle");

        if (newsItems.isEmpty()) {
            System.out.println("Новости не найдены. Возможно, изменилась структура сайта.");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(OUTPUT_FILE))) {
            writer.write("Новости, полученные: " + LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm:ss")));
            writer.newLine();
            writer.newLine();

            for (Element item : newsItems) {
                String title = item.text().trim();
                String date = "Дата не найдена";

                Element parent = item.parent();
                if (parent != null) {
                    Element maybeDate = parent.selectFirst(".blockdate");
                    if (maybeDate != null) {
                        date = maybeDate.text().trim();
                    }
                }

                String result = "Тема: " + title + " | Дата: " + date;
                System.out.println(result);
                writer.write(result);
                writer.newLine();
            }
        }

        System.out.println("Данные успешно сохранены в файл: " + OUTPUT_FILE);
    }
}

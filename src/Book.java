import java.util.Objects;

public class Book {
    private final String isbn;
    private final String title;
    private final String author;
    private final int year;
    private final int pages;

    public Book(String isbn, String title, String author, int year, int pages) {
        this.isbn = requireNonEmpty(isbn, "ISBN");
        this.title = requireNonEmpty(title, "Название");
        this.author = requireNonEmpty(author, "Автор");

        if (year < 1450 || year > 2026) {
            throw new IllegalArgumentException("Год издания должен быть от 1450 до 2026");
        }
        if (pages <= 0) {
            throw new IllegalArgumentException("Количество страниц должно быть больше нуля");
        }

        this.year = year;
        this.pages = pages;
    }

    private static String requireNonEmpty(String value, String fieldName) {
        if (Objects.isNull(value) || value.isEmpty()) {
            throw new IllegalArgumentException("Поле «" + fieldName + "» должно быть непустым");
        }
        return value;
    }

    public String getIsbn() {
        return isbn;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getYear() {
        return year;
    }

    public int getPages() {
        return pages;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Book)) {
            return false;
        }
        Book book = (Book) other;
        return isbn.equals(book.isbn);
    }

    @Override
    public int hashCode() {
        return isbn.hashCode();
    }
}

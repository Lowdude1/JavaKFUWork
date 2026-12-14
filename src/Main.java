public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        //специально любимые взял, особенно кафе, если не читали, то прочьтите обязательно!
        Book cafe = new Book("001", "Кафе на краю земли",
                "Джон Стрелеки", 2003, 160);
        Book comrades = new Book("002", "Три товарища",
                "Эрих Мария Ремарк", 1936, 480);
        Book returnToCafe = new Book("003", "Возвращение в кафе",
                "Джон Стрелеки", 2014, 192);
        Book harryPotter = new Book("004", "Гарри Поттер и узник Аскабана",
                "Джоан Роулинг", 1999, 320);
        Book cleanCode = new Book("005", "Чистый код Java",
                "Роберт Мартин", 2008, 464);

        library.add(returnToCafe);
        library.add(cafe);
        library.add(comrades);
        library.add(harryPotter);
        library.add(cleanCode);

        System.out.println("Все книги:");
        for (Book book : library.getAll()) {
            System.out.println(book.getIsbn() + " — " + book.getTitle());
        }

        System.out.println("\nПоиск по ISBN 003:");
        String foundTitle = library.findByIsbn("003")
                .map(Book::getTitle)
                .orElse("Книга не найдена");
        System.out.println(foundTitle);

        System.out.println("\nКниги Джона Стрелеки от старых к новым:");
        System.out.println(library.titlesByAuthor("Джон Стрелеки"));

        System.out.println("\nКниги по авторам:");
        library.groupByAuthor().forEach((author, books) -> {
            System.out.println(author);
            for (Book book : books) {
                System.out.println("  " + book.getTitle());
            }
        });

        System.out.println("\nУдаление книги с ISBN 004:");
        System.out.println(library.remove("004"));
        System.out.println(library.remove("004"));

        try {
            new Book("006", "Новая книга", "Иван Иванов", 1400, 100);
        } catch (IllegalArgumentException e) {
            System.out.println("\nОшибка создания книги: " + e.getMessage());
        }

        try {
            library.add(cafe);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка добавления дубликата: " + e.getMessage());
        }
    }
}
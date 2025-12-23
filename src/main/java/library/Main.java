public class Main {
    public static void main(String[] args) {
        Library library = new Library();

        
        library.addBook(new Book(1, "Война и мир",
                "Л.Н. Толстой", 1869, "978-5-17-090335-2"));
        library.addBook(new Book(2, "Преступление и наказание",
                "Ф.М. Достоевский", 1866, "978-5-17-090336-9"));
        library.addBook(new Book(3, "Анна Каренина",
                "Л.Н. Толстой", 1877, "978-5-17-090337-6"));
        System.out.println("=== Доступные книги ===");
        for (Book book : library.getAvailableBooks()) {
            System.out.println(book);
        }

        System.out.println("\n=== Поиск книг Толстого ===");
        for (Book book : library.findBooksByAuthor("Л.Н. Толстой")) {
            System.out.println(book);
        }

        System.out.println("\n=== Поиск книги по ID 2 ===");
        Book foundBook = library.findBookById(2);
        if (foundBook != null) {
            System.out.println("Найдена: " + foundBook);
        }

        System.out.println("\n=== Выдача книги ID 1 ===");
        boolean borrowed = library.borrowBook(1);
        System.out.println(borrowed ? "Книга выдана успешно" : "Не удалось выдать книгу");

        System.out.println("\n=== Выдача книги ID 2 ===");
        borrowed = library.borrowBook(2);
        System.out.println(borrowed ? "Книга выдана успешно" : "Не удалось выдать книгу");

        System.out.println("\n=== Доступные книги после выдачи ===");
        for (Book book : library.getAvailableBooks()) {
            System.out.println(book);
        }

        System.out.println("\n=== Возврат книги ID 1 ===");
        boolean returned = library.returnBook(1);
        System.out.println(returned ? "Книга возвращена успешно" : "Не удалось вернуть книгу");

        System.out.println("\n=== Журнал операций ===");
        library.printOperationLog();
        /// ////////////////
    }
}
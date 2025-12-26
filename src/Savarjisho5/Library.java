package Savarjisho5;

public class Library {
    int id;
    String name;

    public Library(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public void printInfo() {
        System.out.println("Library: ID=" + id + ", Name=" + name);

        class Book {
            int bookId;
            String bookName;

            public Book(int bookId, String bookName) {
                this.bookId = bookId;
                this.bookName = bookName;
            }

            public void printInfo() {
                System.out.println("Book: ID=" + bookId + ", Name=" + bookName);
            }
        }

        Book b = new Book(101, "Java Programming");
        b.printInfo();
    }
}



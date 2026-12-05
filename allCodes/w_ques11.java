package allCodes;

class Book {
    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Book [Title: " + title + ", Author: " + author + ", Year: " + year + "]";
    }
}

public class w_ques11 {
    public static void main(String[] args) {
        Book b = new Book("Java Programming", "James Gosling", 2024);
        System.out.println(b);
    }
}
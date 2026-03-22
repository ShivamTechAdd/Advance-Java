package org.example.Intermediate;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Stream;


public class IntermediateDemo {
    static Predicate<Book> p = (book) -> book.price < 40;

    public static void main(String[] args) {
        List<Book> books = Arrays.asList(
            new Book("Effective Java", 45.50, "Programming"),
            new Book("Clean Code", 40.00, "Programming"),
            new Book("Design Patterns", 55.75, "Programming"),
            new Book("The Pragmatic Programmer", 42.30, "Programming"),
            new Book("Introduction to Algorithms", 65.00, "Computer Science"),
            new Book("Database System Concepts", 50.20, "Database"),
            new Book("Operating System Concepts", 48.90, "Computer Science"),
            new Book("Artificial Intelligence: A Modern Approach", 70.00, "AI"),
            new Book("Java: The Complete Reference", 38.99, "Programming"),
            new Book("Head First Java", 35.00, "Programming")
        );


        //1.Filtering book cheaper than $40.
        Stream<Book> stream1 = books.stream();
        Stream<Book> stream2 = stream1.filter(p); //stream1.filter(b -> b.price < 40);
        List<Book> bookList = stream2.toList();
        bookList.forEach((book)-> System.out.println(book));
//      bookList.forEach(System.out::println);

        System.out.println();

        books.stream().filter(book -> book.price < 40).forEach(System.out::println);

        System.out.println();

        //2. mapping used for conversion.
        Stream<String>  upperCaseTitles = books.stream()
                .map(book -> book.title.toUpperCase());
        upperCaseTitles.forEach(System.out::println);

        System.out.println();

        //3. sorting
        Stream<Book> sortedBooks = books.stream()
                .sorted(Comparator.comparing(book->book.price));
        sortedBooks.forEach(System.out::println);

        System.out.println();

        //4.Distinct
        Stream<Book> uniqueBooks = books.stream()
                .distinct();
        uniqueBooks.forEach((book)-> System.out.println(book));

        System.out.println();

        //5. Limit
        Stream<Book> bookStream = books.stream()
                .limit(5);
        bookStream.forEach(System.out::println);

        System.out.println();

        Stream<Book> ss = books.stream()
                .sorted(Comparator.comparing(book->book.price))
                .limit(3);
        ss.forEach(System.out::println);

        System.out.println();

        //6. Skip first 3 book
        Stream<Book> skip = books.stream()
                .skip(2);
        skip.forEach(System.out::println);
//        skip.forEach((book)-> System.out.println(book));

    }
}

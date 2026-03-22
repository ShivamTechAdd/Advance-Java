package org.example.Intermediate;

public class Book {
    String title;
    int publicationyear;
    Double price;
    String category;

    public Book(String title,double price,String category) {
        this.title = title;
        this.price=price;
        this.category=category;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + title + '\'' +
                ", publicationyear=" + publicationyear +
                ", price=" + price +
                ", category='" + category + '\'' +
                '}';

    }
}

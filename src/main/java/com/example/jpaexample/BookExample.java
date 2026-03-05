package com.example.jpaexample;

import com.example.jpaexample.entity.Book;

import java.math.BigDecimal;

public class BookExample {
    public static void main(String[] args) {
        // Создаем книгу
        Book book = new Book();
        book.setTitle("Introduction to Java");
        book.setAuthor("JetBrains");
        book.setPublisher("E-Docs");
        book.setPublishYear(2026);
        book.setPrice(new BigDecimal("0.00"));

/*
        // Сохраняем - JPA сам сгенерирует SQL!
        BookJpaExample.saveBook(book);
        System.out.println("Книга сохранена с ID: " + book.getId());

        // Получаем (ищем в БД)
        Book foundBook = BookJpaExample.findBookById(book.getId());
        System.out.println("Найденная книга: " + foundBook);
*/
        Book foundBook = BookJpaExample.findBookByTitle(book.getTitle());
        if (foundBook != null) {
            System.out.println("Найдена книга: " + foundBook);
        } else {
            System.out.println("Книга " + book.getTitle() + " не найдена!");
        }

    }
}

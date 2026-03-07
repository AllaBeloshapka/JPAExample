package com.example.jpaexample;

import com.example.jpaexample.entity.Book;

import java.math.BigDecimal;

public class BookExample {
    public static void main(String[] args) {
        // Создаю объект книги.
// Это обычный Java-объект, который соответствует таблице books в базе.
        Book book = new Book();


          // Заполняю поля книги.
         // Эти значения потом будут записаны в базу данных.
        book.setTitle("Introduction to Java");
        book.setAuthor("JetBrains");
        book.setPublisher("E-Docs");
        book.setPublishYear(2026);


// Сохраняю книгу в базу.
// saveBook - это метод, который использует JPA и внутри делает INSERT в таблицу.
        BookJpaExample.saveBook(book);


        // Проверяю, что книга действительно сохранилась.
        // Ищу книгу по её id и вывожу результат в консоль.
        System.out.println(BookJpaExample.findBookById(book.getId()));


        // меняю цену книги.
        book.setPrice(new BigDecimal("9.99"));


       // updateBook - метод, который делает UPDATE.
        BookJpaExample.updateBook(book);


        // findAllBooks - это метод, который выполняет JPQL запрос и возвращает список книг.
        System.out.println(BookJpaExample.findAllBooks());


       //deleteBook - это метод, который удаляет в базе.
        BookJpaExample.deleteBook(book.getId());


         // Закрываю EntityManagerFactory в конце работы приложения.
        BookJpaExample.close();
    }
}

package com.example.jpaexample;

// Это моя сущность (Entity). Это обычный Java-класс, который соответствует таблице "books" в базе.
import com.example.jpaexample.entity.Book;

// Это JPA-классы: EntityManager, EntityTransaction, TypedQuery и т.д.
// Они помогают работать с базой данных через объекты, а не через SQL вручную.
import jakarta.persistence.*;

import java.util.List;

public class BookJpaExample {

    // EntityManagerFactory - это "фабрика", которая умеет создавать EntityManager
    // ВАЖНО: EMF создаётся один раз на всё приложение, потому что это "тяжёлый" объект
    private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("library-persistence-unit");


    // ============== CREATE (создание / сохранение) =================

      // Метод сохраняет книгу в базу.
    // Если у книги id == null, то JPA сделает INSERT (добавит новую строку в таблицу).
    public static void saveBook(Book book) {

        // EntityManager - это как "менеджер" / "сеанс" работы с базой.
        EntityManager em = emf.createEntityManager();

          // EntityTransaction - это транзакция.
        // Транзакция нужна, чтобы изменения в базе были "либо все сразу, либо никак".
        EntityTransaction et = em.getTransaction();

        try {
            // Начинаем транзакцию
            et.begin();

            // persist(book) говорит JPA: "сохрани этот объект в базе"
            // JPA сам сформирует SQL INSERT.
            em.persist(book);

            // Подтверждаем транзакцию: теперь данные реально записались в базу
            et.commit();

        } catch (Exception e) {

            // Если во время сохранения что-то пошло не так - откатываем изменения
            if (et.isActive()) {
                et.rollback();
            }

            // Пробрасываем ошибку дальше, чтобы мы её увидели в консоли
            throw e;

        } finally {
            // В любом случае закрываем EntityManager, чтобы не оставлять "подвисшие" ресурсы
            em.close();
        }
    }


    // =============== READ BY ID (получить по id) =================

    // Метод ищет книгу по её id
    // Если книга есть, то вернётся объект Book.
    // Если книги нет, то вернётся null.
    public static Book findBookById(Long id) {

        // Создаём EntityManager для этой операции
        EntityManager em = emf.createEntityManager();

        try {
            // JPA сам делает SELECT и сам заполняет объект Book
            return em.find(Book.class, id);   // em.find(Book.class, id) - это "найти Book по id"

        } finally {
            // Закрываем EntityManager
            em.close();
        }
    }


    // =============== READ ALL (получить все книги) =================

    // Метод возвращает список всех книг из таблицы.
    public static List<Book> findAllBooks() {

        EntityManager em = emf.createEntityManager();

        try {
            // TypedQuery - это "типизированный запрос", который возвращает именно Book.
            // JPQL работает с классами и полями, а не с таблицами и колонками.

            // "SELECT b FROM Book b"
            // - Book тут означает Entity-класс Book (а не таблицу books)
            // - b - это просто псевдоним (как переменная)
            TypedQuery<Book> query =
                    em.createQuery("SELECT b FROM Book b", Book.class);

            // Выполняем запрос и получаем список
            return query.getResultList();

        } finally {
            // Закрываем EntityManager
            em.close();
        }
    }


    // =============== UPDATE (обновление) =================

     // Метод обновляет книгу
    // по id JPA понимает, какую строку таблицы нужно обновить.
    public static void updateBook(Book book) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            // Начинаем транзакцию
            et.begin();

            // merge(book) - это "обнови данные этой книги в базе".
            em.merge(book);

            // Подтверждаем изменения
            et.commit();

        } catch (Exception e) {

            // При ошибке откатываем транзакцию
            if (et.isActive()) {
                et.rollback();
            }

            throw e;

        } finally {
            // Закрываем EntityManager
            em.close();
        }
    }


    // =============== DELETE (удаление) =================

    // Метод удаляет книгу по id
    public static void deleteBook(Long id) {

        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        try {
            // Начинаем транзакцию
            et.begin();

            // Сначала нужно найти книгу в базе
            // (потому что remove() работает с "живым" объектом, который управляется EntityManager).
            Book book = em.find(Book.class, id);

            // Если книга найдена - удаляем
            if (book != null) {
                // remove(book) - JPA сделает DELETE FROM books WHERE id = ...
                em.remove(book);
            }

            // Подтверждаем удаление
            et.commit();

        } catch (Exception e) {

            // При ошибке откатываем изменения
            if (et.isActive()) {
                et.rollback();
            }

            throw e;

        } finally {
            // Закрываем EntityManager
            em.close();
        }
    }


    // ================ CLOSE FACTORY (закрыть фабрику) ===============

    // Этот метод закрывает EntityManagerFactory.
    // После emf.close() уже нельзя нормально создавать новые EntityManager.
    public static void close() {
        emf.close();
    }
}
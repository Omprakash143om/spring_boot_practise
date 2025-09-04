package com.example.demo;

import java.util.ArrayList;
// import com.example.demo.Book;

public interface BookRepository {
    ArrayList<Book> getBooks();

    Book getBookById(int bookId);
}

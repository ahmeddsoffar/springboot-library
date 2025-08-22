package com.soffar.mylibraryspring.repository;

import com.soffar.mylibraryspring.entity.Book;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookRepository extends JpaRepository<Book, Long> {

}

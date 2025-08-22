package com.soffar.mylibraryspring.config;

import com.github.javafaker.Faker;
import com.soffar.mylibraryspring.entity.Book;
import com.soffar.mylibraryspring.repository.BookRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Locale;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner initDatabase(BookRepository bookRepository) {
        return args -> {
            // Clear the table first
            bookRepository.deleteAll();

            Faker faker = new Faker(new Locale("en"));

            for (int i = 0; i < 10; i++) {
                Book book = Book.builder()
                        .title(faker.book().title())
                        .author(faker.book().author())
                        .year(faker.number().numberBetween(1900, 2024))
                        .build();

                bookRepository.save(book);
            }

            System.out.println("✅ 10 fresh fake books loaded into DB!");
        };
    }
}

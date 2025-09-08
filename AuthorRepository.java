package com.deepak.BookStore.repo;

import com.deepak.BookStore.entity.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}

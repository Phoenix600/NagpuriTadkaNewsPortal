package com.nagpuritadka.NewsPortal.repository;

import com.nagpuritadka.NewsPortal.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
@Repository
public interface AuthorRepository extends JpaRepository<Author, Long> {

    Optional<Author> findByEmail(String email);

    Optional<Author> findByName(String name);
	
	// Search authors by name (case-insensitive) with pagination
	@Query("SELECT a FROM Author a WHERE LOWER(a.name) LIKE LOWER(CONCAT('%', :name, '%'))")
	Page<Author> searchByName(@Param("name") String name, Pageable pageable);
	
	// Find top authors based on article count, with pagination and sorting
	@Query("SELECT a FROM Author a JOIN a.articles ar GROUP BY a.id ORDER BY COUNT(ar) DESC")
	Page<Author> findTopAuthorsByArticleCount(Pageable pageable);
}

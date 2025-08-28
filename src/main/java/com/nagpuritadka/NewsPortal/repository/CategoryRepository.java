package com.nagpuritadka.NewsPortal.repository;

import com.nagpuritadka.NewsPortal.model.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
	Optional<Category> findByName(String name);
	
	// Fetch all categories sorted by name with pagination
	@Query("SELECT c FROM Category c ORDER BY c.name ASC")
	Page<Category> findAllSortedByName(Pageable pageable);
	
	// Fetch popular categories (by number of articles) with pagination
	@Query("SELECT c FROM Category c JOIN c.articles a GROUP BY c.id ORDER BY COUNT(a) DESC")
	Page<Category> findPopularCategories(Pageable pageable);;
}

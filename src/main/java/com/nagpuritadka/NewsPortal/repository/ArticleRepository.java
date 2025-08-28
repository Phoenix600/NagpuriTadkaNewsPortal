package com.nagpuritadka.NewsPortal.repository;

import com.nagpuritadka.NewsPortal.model.Article;
import com.nagpuritadka.NewsPortal.model.Article.Status;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
	
	// Find by status with pagination
	Page<Article> findByStatus(Status status, Pageable pageable);
	
	// Find by category name with pagination
	Page<Article> findByCategory_Name(String categoryName, Pageable pageable);
	
	// Find by author name with pagination
	Page<Article> findByAuthor_Name(String authorName, Pageable pageable);
	
	// Find by tag with pagination
	Page<Article> findByTagsContaining(String tag, Pageable pageable);
	
	// Custom Queries with Pagination
	
	@Query("SELECT a FROM Article a WHERE a.createdAt BETWEEN :startDate AND :endDate")
	Page<Article> findArticlesByDateRange(@Param("startDate") LocalDateTime startDate,
	                                      @Param("endDate") LocalDateTime endDate,
	                                      Pageable pageable);
	
	@Query("SELECT a FROM Article a ORDER BY a.views DESC")
	Page<Article> findTopViewedArticles(Pageable pageable);
	
	@Query("SELECT a FROM Article a WHERE a.status = 'PUBLISHED' AND a.createdAt >= :recentDate")
	Page<Article> findRecentPublishedArticles(@Param("recentDate") LocalDateTime recentDate,
	                                          Pageable pageable);
	
	@Query("SELECT a FROM Article a WHERE LOWER(a.title) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	Page<Article> searchByTitle(@Param("keyword") String keyword, Pageable pageable);
	
	@Query("SELECT a FROM Article a WHERE LOWER(a.content) LIKE LOWER(CONCAT('%', :keyword, '%'))")
	Page<Article> searchByContent(@Param("keyword") String keyword, Pageable pageable);
}

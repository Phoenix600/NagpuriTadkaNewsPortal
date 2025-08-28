package com.nagpuritadka.NewsPortal.repository;

import com.nagpuritadka.NewsPortal.model.BreakingNews;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

@Repository
public interface BreakingNewsRepository extends JpaRepository<BreakingNews, Long>
{
	
	// Fetch most recent breaking news with pagination and sorting
	@Query("SELECT b FROM BreakingNews b ORDER BY b.createdAt DESC")
	Page<BreakingNews> findLatestBreakingNews(Pageable pageable);
	
	// Fetch breaking news linked to a specific article with pagination
	@Query("SELECT b FROM BreakingNews b WHERE b.articleId = :articleId")
	Page<BreakingNews> findByArticleId(@Param("articleId") Long articleId, Pageable pageable);
}

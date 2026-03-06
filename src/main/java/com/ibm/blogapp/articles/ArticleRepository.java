package com.ibm.blogapp.articles;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ArticleRepository extends JpaRepository<ArticleEntity, Long>{

	ArticleEntity findBySlug(String slug);

	List<ArticleEntity> findByTag(String tag);

	List<ArticleEntity> findByAuthorUsername(String author);

}

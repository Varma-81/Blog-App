package com.ibm.blogapp.articles;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ibm.blogapp.dto.CreateArticleRequest;
import com.ibm.blogapp.dto.UpdateArticleRequest;
import com.ibm.blogapp.users.UserEntity;
import com.ibm.blogapp.users.UserRepository;
import com.ibm.blogapp.users.UserService;

@Service
public class ArticleService {

	private final ArticleRepository  articleRepository;
	private final UserRepository userRepository;

	
	
	public ArticleService(ArticleRepository articleRepository, UserRepository userRepository) {
		super();
		this.articleRepository = articleRepository;
		this.userRepository = userRepository;
	}

	public List<ArticleEntity> getArticles(String tag , String author)
	{
		if(tag!=null)
		{
			return articleRepository.findByTag(tag);
		}
		if(author !=null)
		{
			return articleRepository.findByAuthorUsername(author);
		}
		
		return articleRepository.findAll();
	}
	
	public ArticleEntity getArticleBySlug(String slug)
	{
		ArticleEntity article = articleRepository.findBySlug(slug);
		if(article == null)
		{
			throw new ArticleNotFoundException(slug);
		}
		return article;
	}
	
	public ArticleEntity addArticle(CreateArticleRequest dto,Long authorId) {
		
		UserEntity user = userRepository.findById(authorId).orElseThrow(()-> new UserService.UserNotFoundException(authorId));
		ArticleEntity article = new ArticleEntity();
		article.setTitle(dto.getTitle());
		article.setSubtitle(dto.getSubtitle());
		article.setSlug(dto.getTitle().toLowerCase().replaceAll("\\s+","-"));
		article.setBody(dto.getBody());
		article.setTag(dto.getTag());
		article.setAuthor(user);
		return articleRepository.save(article);
	}
	
	public ArticleEntity updateArticle(Long articleId, UpdateArticleRequest dto)
	{
		ArticleEntity article = articleRepository.findById(articleId).orElseThrow(()-> new ArticleService.ArticleNotFoundException(articleId));
		
		if(dto.getTitle() !=null)
		{
			article.setTitle(dto.getTitle());
		}
		if(dto.getSubtitle() !=null)
		{
			article.setSubtitle(dto.getSubtitle());
		}
		
		if(dto.getBody() !=null)
		{
			article.setBody(dto.getBody());
		}
		
		article.setSlug(dto.getTitle().trim().toLowerCase().replaceAll("\\s+", "-"));
		return articleRepository.save(article);
		
	}
	
	public static class ArticleNotFoundException extends IllegalArgumentException{
		
		public ArticleNotFoundException(String slug) {
			super("Article"+slug+"Not Found");
		}
		
		public ArticleNotFoundException(Long articleId) {
			super("Article"+articleId+"Not Found");
		}
	}
	
}

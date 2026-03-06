package com.ibm.blogapp.comments;

import java.util.Date;

import org.springframework.data.annotation.CreatedDate;

import com.ibm.blogapp.articles.ArticleEntity;
import com.ibm.blogapp.users.UserEntity;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="comments")
public class CommentEntity 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Nonnull
	private Long id;
	
	@Nullable
	private String title;
	
	@Nonnull
	private String body;
	
	@CreatedDate
	private Date createdAt;
	
	//Many comments belong to one article.
	@ManyToOne
	@JoinColumn(name="articleId",nullable = false)
	private ArticleEntity article;
	
	
	//many comments can be authored by the same single user.
	@ManyToOne
	@JoinColumn(name="authorId",nullable = false)
	private UserEntity author;
	
	public CommentEntity() {
		// TODO Auto-generated constructor stub
	}
	

	public CommentEntity(Long id, String title, String body, Date createdAt, ArticleEntity article, UserEntity author) {

		this.id = id;
		this.title = title;
		this.body = body;
		this.createdAt = createdAt;
		this.article = article;
		this.author = author;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getBody() {
		return body;
	}

	public void setBody(String body) {
		this.body = body;
	}

	public Date getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Date createdAt) {
		this.createdAt = createdAt;
	}

	public ArticleEntity getArticle() {
		return article;
	}

	public void setArticle(ArticleEntity article) {
		this.article = article;
	}

	public UserEntity getAuthor() {
		return author;
	}

	public void setAuthor(UserEntity author) {
		this.author = author;
	}
	
	
	
	
}

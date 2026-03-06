package com.ibm.blogapp.articles;

import java.util.Date;

import org.springframework.data.annotation.CreatedDate;

import com.ibm.blogapp.users.UserEntity;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "article")
public class ArticleEntity 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(nullable = false)
	private Long id;
	
	@Column(unique=true)
	private String slug;
	
	@Nonnull
	private String title;
	
	@Nullable
	private String subtitle;
	
	@Nonnull
	private String body;
	
	@Nullable
	private String tag;
	
	@CreatedDate
	private Date createdAt;
	
	@ManyToOne
	@JoinColumn(name= "authorId",nullable = false)
	private UserEntity author;
	
	public ArticleEntity() {
		// TODO Auto-generated constructor stub
	}

	

	public ArticleEntity(Long id, String slug, String title, String subtitle, String body, String tag, Date createdAt,
			UserEntity author) {
		this.id = id;
		this.slug = slug;
		this.title = title;
		this.subtitle = subtitle;
		this.body = body;
		this.tag = tag;
		this.createdAt = createdAt;
		this.author = author;
	}



	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getSlug() {
		return slug;
	}

	public void setSlug(String slug) {
		this.slug = slug;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getSubtitle() {
		return subtitle;
	}

	public void setSubtitle(String subtitle) {
		this.subtitle = subtitle;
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

	public UserEntity getAuthor() {
		return author;
	}

	public void setAuthor(UserEntity author) {
		this.author = author;
	}

	public String getTag() {
		return tag;
	}

	public void setTag(String tag) {
		this.tag = tag;
	}
	
	
}

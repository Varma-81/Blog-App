package com.ibm.blogapp.articles;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ibm.blogapp.users.UserEntity;

@RestController
@RequestMapping("/articles")
public class ArticleController {
	
	@GetMapping("")
	public String getArticles() {
		return "get All the articles";
	}
	
	@GetMapping("/{id}")
	public String getArticleById(@PathVariable("id") Long userId)
	{
		return "Get Article By Id";
	}
	
	@PostMapping("")
	public String addArticle(@AuthenticationPrincipal UserEntity user)
	{
		return "Add an Article"+user.getUsername();
	}
	
}

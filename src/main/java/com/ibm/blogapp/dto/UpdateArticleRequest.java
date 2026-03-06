package com.ibm.blogapp.dto;

import jakarta.annotation.Nullable;

public class UpdateArticleRequest {

	@Nullable
	private String title;
	
	@Nullable
	private String subtitle;
	
	@Nullable
	private String body;
	
	
	public UpdateArticleRequest() {
		// TODO Auto-generated constructor stub
	}
	
	
	public UpdateArticleRequest(String title, String subtitle, String body) {
		this.title = title;
		this.subtitle = subtitle;
		this.body = body;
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
	
	
}

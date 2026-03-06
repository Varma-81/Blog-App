package com.ibm.blogapp.dto;

import jakarta.annotation.Nonnull;
import jakarta.annotation.Nullable;

public class CreateArticleRequest {

	@Nonnull
	private String title;
	
	@Nonnull
	private String body;
	
	@Nullable
	private String subtitle;
	
	@Nullable
	private String tag;

	public CreateArticleRequest() {
		// TODO Auto-generated constructor stub
	}
	

	public CreateArticleRequest(String title, String body, String subtitle, String tag) {
		this.title = title;
		this.body = body;
		this.subtitle = subtitle;
		this.tag = tag;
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


	public String getSubtitle() {
		return subtitle;
	}

	public void setSubtitle(String subtitle) {
		this.subtitle = subtitle;
	}


	public String getTag() {
		return tag;
	}


	public void setTag(String tag) {
		this.tag = tag;
	}
	
	
}

package com.example.quiz_service.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class QuizDto {
	@Id
	private String categoryName;
	private int numQuestions;
	private String title;
	public String getCategoryName() {
		return categoryName;
	}
	public void setCategoryName(String categoryName) {
		this.categoryName = categoryName;
	}
	public int getNumQuestions() {
		return numQuestions;
	}
	public void setNumQuestions(int numQuestions) {
		this.numQuestions = numQuestions;
	}
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	
	

}

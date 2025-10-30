package com.example.question_service.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.question_service.Entity.Questions;

public interface questionDao extends JpaRepository<Questions, Integer> {
	
	List<Questions> getByCategory(String category);

	@Query(value = "select q.id from questions q where q.category= :category order by rand() limit :numQ", nativeQuery=true)
	List<Integer> findRandomQuestionsByCategory(String category, int numQ);

	
}

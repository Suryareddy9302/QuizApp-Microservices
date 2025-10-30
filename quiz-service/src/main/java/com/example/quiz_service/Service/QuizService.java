package com.example.quiz_service.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.example.quiz_service.Entity.QuestionWrapper;
import com.example.quiz_service.Entity.Quiz;
import com.example.quiz_service.Entity.Response;
import com.example.quiz_service.Repository.QuizDao;
import com.example.quiz_service.feign.QuizInterface;

@Service
public class QuizService {

	//@Autowired
	//questionDao questionDao;
	
	@Autowired
	QuizDao quizDao;
	
	@Autowired
	QuizInterface quizInterface;
	
	public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
		
		List<Integer> questions = quizInterface.createQuiz(category, numQ).getBody();
//		
		Quiz quiz = new Quiz();
		quiz.setTitle(title);
		quiz.setQuestions(questions);
		
		quizDao.save(quiz);
		
		return new ResponseEntity<>("Success", HttpStatus.CREATED);
		
		
	}

	public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(int id) {
	    Quiz quiz = quizDao.findById(id).get();
	    
	    List<Integer> questionIds = quiz.getQuestions();
	    
	    ResponseEntity<List<QuestionWrapper>> questions = quizInterface.getQuestionsFromId(questionIds);
//	    if (quiz.isEmpty()) {
//	        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
//	    }

//	    List<Questions> questionsFromDB = quiz.get().getQuestions();
//	    List<QuestionWrapper> questionsForUsers = new ArrayList<>();
//
//	    for (Questions q : questionsFromDB) {
//	        QuestionWrapper QA = new QuestionWrapper(
//	            q.getId(),
//	            q.getQuestion(),
//	            q.getOption1(),
//	            q.getOption2(),
//	            q.getOption3(),
//	            q.getOption4()
//	        );
//	        questionsForUsers.add(QA);
//	    }

	    return questions;
	}

	public ResponseEntity<Integer> calculateResult(int id, List<Response> responses) {
//		Quiz quiz = quizDao.findById(id).get();
//		List<Questions> questions = quiz.getQuestions();
		//int right=0;
//		Dint i=0;
//		
//		for(Response response : responses)
//		{
//			if(response.getResponse().equals(questions.get(i).getCorrectOption())){
//				right++;
//			}
//			i++;
//		}
		
		ResponseEntity<Integer> score = quizInterface.submitQuiz(id, responses);
		return score;
	}

	

}

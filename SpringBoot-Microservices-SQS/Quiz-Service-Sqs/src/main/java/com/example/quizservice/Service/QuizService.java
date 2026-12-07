package com.example.quizservice.Service;


import com.example.quizservice.DTO.CommonDTO;
import com.example.quizservice.DTO.QuestionDTO;
import com.example.quizservice.Messaging.SqsMessagePublish;
import com.example.quizservice.Model.Quiz;
import com.example.quizservice.Repository.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

@Service
public class QuizService {

    @Autowired
    QuizRepo quizRepo;

    @Autowired
    SqsMessagePublish sqsMessagePublish;


    public ResponseEntity<Object> generatequiz(CommonDTO commonDTO)
            throws ExecutionException, InterruptedException, TimeoutException {

        commonDTO.setOperation("generate");
        Object response =  sqsMessagePublish.publish(commonDTO);

        return new ResponseEntity<>(response,HttpStatus.OK);
    }

    public ResponseEntity<Object> getquiz(CommonDTO commonDTO)
            throws ExecutionException, InterruptedException, TimeoutException {

        Quiz quiz = quizRepo.findById(commonDTO.getQuizid())
                .orElseThrow(() ->
                        new RuntimeException("Quiz not found: " + commonDTO.getQuizid()));

        List<Integer> questions = quiz.getQuestionids();

        CommonDTO commonDTO1 = new CommonDTO();
        commonDTO1.setQuestionids(questions);
        commonDTO1.setOperation("getquestions");

        Object response = sqsMessagePublish.publish(commonDTO1);
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
//    public ResponseEntity<Integer> submitquiz(int id, List<ResponseDTO> responses) {
//        return feignInterface.result(responses);
//    }

}

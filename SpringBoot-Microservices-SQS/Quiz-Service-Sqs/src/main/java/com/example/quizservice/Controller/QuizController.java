package com.example.quizservice.Controller;


import com.example.quizservice.DTO.CommonDTO;
import com.example.quizservice.Service.QuizService;
import com.example.quizservice.DTO.QuestionDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;


    @PostMapping("Generatequiz")
    public ResponseEntity<Object> generatequiz(@RequestBody CommonDTO commonDTO) throws ExecutionException, InterruptedException, TimeoutException {
        return quizService.generatequiz(commonDTO);
    }

    @PostMapping("getquiz")
    public ResponseEntity<Object> getquiz(@RequestBody CommonDTO commonDTO) throws ExecutionException, InterruptedException, TimeoutException {
        return quizService.getquiz(commonDTO);
    }
//
//    @PostMapping("submit/{id}")
//    public ResponseEntity<Integer> submit(@PathVariable int id,  @RequestBody List<ResponseDTO> responses){
//        return quizService.submitquiz(id, responses);
//    }



}

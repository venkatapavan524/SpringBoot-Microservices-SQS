package com.example.questionservice.Messaging;

import com.example.questionservice.DTO.CommonDTO;
import com.example.questionservice.DTO.QuestionDTO;
import com.example.questionservice.Model.Question;
import com.example.questionservice.Service.QuestionService;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SqsMessageListener {

    @Autowired
    QuestionService questionService;

    @Autowired
    SqsResponsePublisher sqsResponsePublisher;

    @SqsListener("${app.sqs.request-queue}")
    public void receive(CommonDTO commonDTO, @Header("correlationId") String correlationId){

        switch (commonDTO.getOperation()){
            case "generate":
                List<Integer> questionids = questionService.generate(commonDTO.getCategory(),commonDTO.getNoofquestions());
                CommonDTO commonDTO1 = new CommonDTO();
                commonDTO1.setQuestionids(questionids);
                commonDTO1.setOperation("generate");
                commonDTO1.setTitle(commonDTO.getTitle());
                sqsResponsePublisher.sendresponse(commonDTO1,correlationId);
                break;
            case "getquestions":
                List<Integer> questionIds = commonDTO.getQuestionids();
                List<QuestionDTO> questions = questionService.getquestions(questionIds);

                CommonDTO commonDTO2 = new CommonDTO();
                commonDTO2.setOperation("getquestions");
                commonDTO2.setQuestions(questions);
                sqsResponsePublisher.sendresponse(commonDTO2, correlationId);
                break;

            default:
                System.out.println("Default");
        }
    }
}

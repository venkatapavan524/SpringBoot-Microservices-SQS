package com.example.quizservice.Messaging;

import com.example.quizservice.DTO.CommonDTO;
import com.example.quizservice.DTO.QuestionDTO;
import com.example.quizservice.Model.Quiz;
import com.example.quizservice.PendingRequestStore;
import com.example.quizservice.Repository.QuizRepo;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.Message;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class SqsResponseListener {

    @Autowired
    private PendingRequestStore pendingRequestStore;

    @Autowired
    QuizRepo quizRepo;

    @SqsListener("${app.sqs.response-queue}")
    public void response(CommonDTO commonDTO, @Header("correlationId") String correlationId){
        switch (commonDTO.getOperation()) {
            case "generate":
                String messagebody = commonDTO.getQuestionids().toString();
                pendingRequestStore.completeRequest(correlationId, messagebody);
                Quiz q = new Quiz();
                q.setQuestionids(commonDTO.getQuestionids());
                q.setTitle(commonDTO.getTitle());
                quizRepo.save(q);

                System.out.println("Response back from question service is : " + messagebody + correlationId);
                break;
            case "getquestions":
                List<QuestionDTO> finalquestions = commonDTO.getQuestions();
                pendingRequestStore.completeRequest(correlationId, finalquestions);
                break;
        }


    }
}

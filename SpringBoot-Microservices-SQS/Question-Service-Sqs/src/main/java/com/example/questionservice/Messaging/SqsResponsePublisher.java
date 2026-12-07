package com.example.questionservice.Messaging;

import com.example.questionservice.DTO.CommonDTO;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.messaging.Message;
import org.springframework.stereotype.Component;

@Component
public class SqsResponsePublisher {

    @Value("${app.sqs.response-queue}")
    private String responsequeue;

    private SqsTemplate sqsTemplate;

    public SqsResponsePublisher(SqsTemplate sqsTemplate){
        this.sqsTemplate = sqsTemplate;
    }

    public String sendresponse(CommonDTO commonDTO, String correlationId){
        sqsTemplate.send(s -> s.queue(responsequeue)
                .payload(commonDTO)
                .header("correlationId", correlationId));

        return "Response from Question Service is : " + commonDTO.getQuestionids() + correlationId;
    }
}

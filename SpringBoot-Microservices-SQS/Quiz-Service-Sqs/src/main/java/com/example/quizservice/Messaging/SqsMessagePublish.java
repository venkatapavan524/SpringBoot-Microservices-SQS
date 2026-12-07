package com.example.quizservice.Messaging;

import com.example.quizservice.DTO.CommonDTO;
import com.example.quizservice.PendingRequestStore;
import io.awspring.cloud.sqs.operations.SqsTemplate;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

@Component
public class SqsMessagePublish {

    private SqsTemplate sqsTemplate;
    private PendingRequestStore pendingRequestStore;

    public SqsMessagePublish(SqsTemplate sqsTemplate, PendingRequestStore pendingRequestStore){
        this.sqsTemplate = sqsTemplate;
        this.pendingRequestStore = pendingRequestStore;
    }

    @Value("${app.sqs.request-queue}")
    private String queuename;

    public Object publish(CommonDTO commonDTO) throws ExecutionException, InterruptedException, TimeoutException {
        String correlationId = UUID.randomUUID().toString();

        CompletableFuture<Object> future = pendingRequestStore.createRequest(correlationId);

        sqsTemplate.send( s -> s
                .queue(queuename)
                .payload(commonDTO)
                .header("correlationId",correlationId));
        Object response = future.get(30, TimeUnit.SECONDS);
        return response;

    }
}

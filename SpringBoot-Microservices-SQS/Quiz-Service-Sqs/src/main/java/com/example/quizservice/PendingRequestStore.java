package com.example.quizservice;

import org.springframework.stereotype.Component;

import java.util.Map;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;

@Component
public class PendingRequestStore {

    private Map<String, CompletableFuture<Object>> pendingRequests = new ConcurrentHashMap<>();


    public CompletableFuture<Object> createRequest(String correlationId){

        CompletableFuture<Object> future = new CompletableFuture<>();
        pendingRequests.put(correlationId,future);
        return future;
    }

    public void completeRequest(String correlationId, Object response) {

        CompletableFuture<Object> future = pendingRequests.remove(correlationId);

        if (future != null) {
            future.complete(response);
        }
    }

}

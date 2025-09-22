package com.grpc.customgrpc.service;


import com.grpc.banking.ChatMessage;
import com.grpc.banking.ChatResponse;
import com.grpc.banking.ChatServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

import java.util.UUID;

@GrpcService
public class ChatServiceServer extends ChatServiceGrpc.ChatServiceImplBase {

    @Override
    public StreamObserver<ChatMessage> startChat(StreamObserver<ChatResponse> responseObserver) {
        // Генерируем уникальный ID для каждой сессии чата
        String sessionId = UUID.randomUUID().toString();
        System.out.println("Starting new chat session: " + sessionId);
        return new ChatStreamObserver(responseObserver, sessionId);
    }

}

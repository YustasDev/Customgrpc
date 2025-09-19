package com.grpc.customgrpc.service;


import com.grpc.banking.ChatMessage;
import com.grpc.banking.ChatResponse;
import com.grpc.banking.ChatServiceGrpc;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

@GrpcService
public class ChatServiceServer extends ChatServiceGrpc.ChatServiceImplBase {

    @Override
    public StreamObserver<ChatMessage> startChat(StreamObserver<ChatResponse> responseObserver) {
        return new ChatStreamObserver(responseObserver);
    }

}

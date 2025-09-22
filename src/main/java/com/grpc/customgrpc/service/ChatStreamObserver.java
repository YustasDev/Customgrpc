package com.grpc.customgrpc.service;


import com.grpc.banking.ChatMessage;
import com.grpc.banking.ChatResponse;
import io.grpc.stub.StreamObserver;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class ChatStreamObserver implements StreamObserver<ChatMessage> {

    private final StreamObserver<ChatResponse> responseObserver;
    private final String sessionId;

    public ChatStreamObserver(StreamObserver<ChatResponse> responseObserver, String sessionId) {
        this.responseObserver = responseObserver;
        this.sessionId = sessionId;
    }

    @Override
    public void onNext(ChatMessage chatMessage) {
        // Handle the client's message
        String sender = chatMessage.getSender();
        String message = chatMessage.getMessage();

        System.out.println("Received message from: " + sender);
        System.out.println("Message: " + message);

        ChatResponse.Builder response = ChatResponse.newBuilder().setSender("Server");

        switch (message) {
            case "Hi":
                response.setMessage("Hello how can i help you today.");
                break;
            case "I need to know my account balance":
                response.setMessage("Ok. Please type the otp recieved on your registered phone");
                break;
            case "5050":
                response.setMessage("Ok. The account balance is 300");
                break;
            default:
                response.setMessage("Invalid OTP");
                break;
        }
        
        responseObserver.onNext(response.build());
    }

    @Override
    public void onError(Throwable throwable) {
        
        log.error("gRPC stream error for session {}:", this.sessionId, throwable);

        // 2. Выполняем ту же логику очистки, что и при штатном завершении.
        cleanupAfterSession();
    }

    @Override
    public void onCompleted() {
        System.out.println("Chat session completed: " + sessionId);

        // Выполняем очистку ресурсов
        cleanupAfterSession();

        // Завершение потока ответа клиенту (этот вызов должен быть последним)
        responseObserver.onCompleted();
    }

    /**
     * Единый метод для очистки всех ресурсов, связанных с сессией.
     * Вызывается как при штатном завершении (onCompleted), так и при ошибке (onError).
     */
    private void cleanupAfterSession() {
        // 1. Очистка кэша, связанного с этой сессией
        clearUserCache(this.sessionId);

        // 2. Удаление временных файлов, созданных во время сессии
        deleteTemporaryUserData(this.sessionId);
    }

    /**
     * Пример метода для очистки кэша.
     * Реализация этого метода будет зависеть от системы кэширования (например, Caffeine, Redis, Spring Cache).
     * @param sessionId Уникальный идентификатор сессии.
     */
    private void clearUserCache(String sessionId) {
        // TODO: Добавьте здесь реальную логику очистки кэша.
        // Например: cacheManager.getCache("user-session-cache").evict(sessionId);
        System.out.println("Placeholder: Clearing cache for session " + sessionId);
    }

    /**
     * Пример метода для удаления временных файлов.
     * Реализация будет зависеть от того, как и где хранятся временные файлы.
     * @param sessionId Уникальный идентификатор сессии.
     */
    private void deleteTemporaryUserData(String sessionId) {
        // TODO: Добавьте здесь реальную логику удаления временных файлов.
        // Например:
        // Path tempFilePath = Paths.get("/tmp/grpc-sessions/", sessionId + ".tmp");
        // try {
        //     Files.deleteIfExists(tempFilePath);
        //     System.out.println("Successfully deleted temporary file: " + tempFilePath);
        // } catch (IOException e) {
        //     System.err.println("Failed to delete temporary file for session " + sessionId + ": " + e.getMessage());
        // }
        System.out.println("Placeholder: Deleting temporary data for session " + sessionId);
    }
}
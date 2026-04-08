package com.quiz;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        System.out.println("Online Quiz System Backend is starting...");
        System.out.println("Quiz Evaluator loaded and waiting for incoming requests on port 8080.");
        
        // Keep the application running so Kubernetes doesn't crash it
        while (true) {
            Thread.sleep(10000);
        }
    }
}

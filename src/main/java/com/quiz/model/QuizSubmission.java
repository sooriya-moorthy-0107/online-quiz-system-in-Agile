package com.quiz.model;

import java.util.Map;

public class QuizSubmission {
    private String userId;
    private String quizId;
    // Map of questionId to selectedAnswer
    private Map<String, String> answers;

    public QuizSubmission(String userId, String quizId, Map<String, String> answers) {
        this.userId = userId;
        this.quizId = quizId;
        this.answers = answers;
    }

    public String getUserId() {
        return userId;
    }

    public String getQuizId() {
        return quizId;
    }

    public Map<String, String> getAnswers() {
        return answers;
    }
}

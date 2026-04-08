package com.quiz.service;

import com.quiz.model.Question;
import com.quiz.model.QuizSubmission;

import java.util.List;
import java.util.Map;

public class QuizEvaluator {

    /**
     * Evaluates a quiz submission against the actual questions.
     * @param questions List of questions in the quiz
     * @param submission The user's submitted answers
     * @return The calculated score (number of correct answers)
     */
    public int evaluate(List<Question> questions, QuizSubmission submission) {
        if (questions == null || submission == null || submission.getAnswers() == null) {
            throw new IllegalArgumentException("Questions and submission answers cannot be null");
        }

        int score = 0;
        Map<String, String> userAnswers = submission.getAnswers();

        for (Question question : questions) {
            String userAnswer = userAnswers.get(question.getId());
            if (isAnswerCorrect(question, userAnswer)) {
                score++;
            }
        }

        return score;
    }

    /**
     * Validates if a single given answer is correct for the question.
     * @param question The question object
     * @param userAnswer The answer provided by the user
     * @return true if correct, false otherwise
     */
    public boolean isAnswerCorrect(Question question, String userAnswer) {
        if (question == null || question.getCorrectAnswer() == null) {
            return false;
        }
        return question.getCorrectAnswer().equals(userAnswer);
    }
}

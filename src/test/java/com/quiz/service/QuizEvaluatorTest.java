package com.quiz.service;

import com.quiz.model.Question;
import com.quiz.model.QuizSubmission;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class QuizEvaluatorTest {

    private QuizEvaluator evaluator;
    private List<Question> sampleQuestions;

    @BeforeEach
    public void setUp() {
        evaluator = new QuizEvaluator();
        
        Question q1 = new Question("q1", "What is 2+2?", Arrays.asList("3", "4", "5"), "4");
        Question q2 = new Question("q2", "Capital of France?", Arrays.asList("London", "Paris", "Berlin"), "Paris");
        Question q3 = new Question("q3", "Is Java object-oriented?", Arrays.asList("Yes", "No"), "Yes");
        
        sampleQuestions = Arrays.asList(q1, q2, q3);
    }

    @Test
    public void testCorrectAnswerValidation() {
        Question q = sampleQuestions.get(0); // "What is 2+2?" -> "4"
        
        assertTrue(evaluator.isAnswerCorrect(q, "4"));
        assertFalse(evaluator.isAnswerCorrect(q, "3"));
        assertFalse(evaluator.isAnswerCorrect(q, "5"));
        assertFalse(evaluator.isAnswerCorrect(q, null));
    }

    @Test
    public void testScoreCalculationAllCorrect() {
        Map<String, String> answers = new HashMap<>();
        answers.put("q1", "4");
        answers.put("q2", "Paris");
        answers.put("q3", "Yes");
        
        QuizSubmission submission = new QuizSubmission("user1", "quiz1", answers);
        
        int score = evaluator.evaluate(sampleQuestions, submission);
        assertEquals(3, score, "Score should be 3 for all correct answers");
    }

    @Test
    public void testScoreCalculationPartiallyCorrect() {
        Map<String, String> answers = new HashMap<>();
        answers.put("q1", "4");       // Correct
        answers.put("q2", "London");  // Incorrect
        answers.put("q3", "Yes");     // Correct
        
        QuizSubmission submission = new QuizSubmission("user1", "quiz1", answers);
        
        int score = evaluator.evaluate(sampleQuestions, submission);
        assertEquals(2, score, "Score should be 2 for partially correct answers");
    }

    @Test
    public void testScoreCalculationAllWrong() {
        Map<String, String> answers = new HashMap<>();
        answers.put("q1", "5");       // Incorrect
        answers.put("q2", "Berlin");  // Incorrect
        answers.put("q3", "No");      // Incorrect
        
        QuizSubmission submission = new QuizSubmission("user1", "quiz1", answers);
        
        int score = evaluator.evaluate(sampleQuestions, submission);
        assertEquals(0, score, "Score should be 0 for all incorrect answers");
    }
    
    @Test
    public void testScoreCalculationEmptySubmission() {
        Map<String, String> answers = new HashMap<>();
        // No answers provided
        
        QuizSubmission submission = new QuizSubmission("user1", "quiz1", answers);
        
        int score = evaluator.evaluate(sampleQuestions, submission);
        assertEquals(0, score, "Score should be 0 when no answers are provided");
    }
    
    @Test
    public void testExceptionOnNullInput() {
        assertThrows(IllegalArgumentException.class, () -> {
            evaluator.evaluate(null, new QuizSubmission("u1", "q1", new HashMap<>()));
        });
        
        assertThrows(IllegalArgumentException.class, () -> {
            evaluator.evaluate(sampleQuestions, null);
        });
    }
}

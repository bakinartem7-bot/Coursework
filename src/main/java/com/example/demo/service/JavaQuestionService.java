package com.example.demo.service;

import com.example.demo.model.Question;
import org.springframework.stereotype.Service;
import java.util.*;

@Service("javaQuestionService")
class JavaQuestionService implements QuestionService {

    private final Set<Question> questions = new HashSet<>();
    private final Random random = new Random();

    @Override
    public boolean add(String questionText, String answerText) {
        Objects.requireNonNull(questionText, "Question text cannot be null");
        if (questionText.trim().isEmpty()) {
            throw new IllegalArgumentException("Question text cannot be empty or blank");
        }
        Objects.requireNonNull(answerText, "Answer cannot be null");

        return add(new Question(questionText.trim(), answerText.trim()));
    }

    @Override
    public boolean add(Question question) {
        Objects.requireNonNull(question, "Question cannot be null");
        return questions.add(question);
    }

    @Override
    public boolean remove(Question question) {
        Objects.requireNonNull(question, "Question cannot be null");
        return questions.remove(question);
    }

    @Override
    public Collection<Question> getAll() {
        return new ArrayList<>(questions);
    }

    @Override
    public Question getRandomQuestion() {
        if (questions.isEmpty()) {
            return null;
        }

        int randomIndex = random.nextInt(questions.size());
        int currentIndex = 0;

        for (Question q : questions) {
            if (currentIndex == randomIndex) {
                return q;
            }
            currentIndex++;
        }

        return questions.iterator().next();
    }
}

package com.example.demo.service;

import com.example.demo.model.Question;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.*;

@Service
public class ExaminerServiceImpl implements ExaminerService {

    private final QuestionService questionService;

    ExaminerServiceImpl(@Qualifier("javaQuestionService") QuestionService questionService) {
        this.questionService = questionService;
    }

    @Override
    public Collection<Question> getQuestions(int amount) {
        if (amount < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Количество вопросов не может быть отрицательным"
            );
        }

        Collection<Question> allQuestions = questionService.getAll();

        if (amount == 0) {
            return Collections.emptyList();
        }

        if (amount > allQuestions.size()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Запрошено больше вопросов, чем доступно в хранилище. Доступно: " +
                            allQuestions.size() + ", запрошено: " + amount
            );
        }

        Set<Question> result = new HashSet<>();
        List<Question> allQuestionsList = new ArrayList<>(allQuestions);
        Random random = new Random();

        while (result.size() < amount) {
            int randomIndex = random.nextInt(allQuestionsList.size());
            Question randomQuestion = allQuestionsList.get(randomIndex);
            result.add(randomQuestion);
        }

        return new ArrayList<>(result);
    }
}

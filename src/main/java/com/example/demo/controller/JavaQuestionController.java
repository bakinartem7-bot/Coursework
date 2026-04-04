package com.example.demo.controller;

import com.example.demo.model.Question;
import com.example.demo.service.QuestionService;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.Collection;

@RestController
@RequestMapping("/exam/java")
public class JavaQuestionController {


    private final QuestionService questionService;

    public JavaQuestionController(@Qualifier("javaQuestionService") QuestionService questionService) {
        this.questionService = questionService;
    }

    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public Question addQuestion(
            @RequestParam String question,
            @RequestParam String answer) {

        if (question == null || question.trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Текст вопроса не может быть пустым"
            );
        }
        if (answer == null || answer.trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Ответ не может быть пустым или null"
            );
        }

        boolean isAdded = questionService.add(question.trim(), answer.trim());
        if (!isAdded) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Вопрос уже существует"
            );
        }
        return new Question(question.trim(), answer.trim());
    }

    @DeleteMapping("/remove")
    public boolean removeQuestion(
            @RequestParam String question,
            @RequestParam String answer) {

        if (question == null || question.trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Текст вопроса для удаления не может быть пустым"
            );
        }
        if (answer == null || answer.trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Ответ для удаления не может быть пустым или null"
            );
        }

        Question targetQuestion = new Question(question.trim(), answer.trim());
        boolean isRemoved = questionService.remove(targetQuestion);
        if (!isRemoved) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Вопрос не найден для удаления"
            );
        }
        return true;
    }

    @GetMapping
    public Collection<Question> getAllQuestions() {
        Collection<Question> questions = questionService.getAll();
        if (questions == null) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Ошибка получения вопросов"
            );
        }
        return questions;
    }
}

package com.example.demo.controller;

import com.example.demo.model.Question;
import com.example.demo.service.ExaminerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.Collection;

@RestController
@RequestMapping("/exam")
public class ExamController {

    private final ExaminerService examinerService;

    @Autowired
    public ExamController(ExaminerService examinerService) {
        this.examinerService = examinerService;
    }

    @GetMapping("/get/{amount}")
    public Collection<Question> getRandomQuestions(@PathVariable int amount) {
        if (amount < 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Количество вопросов не может быть отрицательным"
            );
        }

        try {
            return examinerService.getQuestions(amount);
        } catch (ResponseStatusException e) {
            // Перебрасываем исключение с тем же статусом — оно уже содержит корректное сообщение
            throw e;
        } catch (Exception e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Ошибка при получении вопросов: " + e.getMessage()
            );
        }
    }

    @GetMapping("/total")
    public int getTotalQuestionsCount() {
        try {
            Collection<Question> allQuestions = examinerService.getQuestions(Integer.MAX_VALUE);
            return allQuestions.size();
        } catch (Exception e) {
            throw new ResponseStatusException(
                    HttpStatus.INTERNAL_SERVER_ERROR,
                    "Ошибка при подсчёте общего количества вопросов"
            );
        }
    }
}

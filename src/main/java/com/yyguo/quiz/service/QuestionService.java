package com.yyguo.quiz.service;

import com.yyguo.quiz.model.question.QSBean;
import com.yyguo.quiz.model.question.QSBeanOut;
import com.yyguo.quiz.model.question.QSBeanOutManage;
import com.yyguo.quiz.model.question.QSBeanPage;

import java.util.List;

public interface QuestionService {
    public int insertQuestion(QSBean qsBean);
    public boolean delQuestion(Integer id);
    public List<QSBeanOut> getQuestions();
    public QSBeanPage page(Integer page, Integer pageSize);
    public  List<QSBeanOutManage> findByName(String keyword);
    boolean updateQuestion(QSBean question);
}

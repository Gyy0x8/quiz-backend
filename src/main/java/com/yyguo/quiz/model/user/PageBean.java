package com.yyguo.quiz.model.user;

import lombok.Data;

import java.util.List;

@Data
public class PageBean {
    private Integer total;
    private List<User> rows;
}

package com.yyguo.quiz.model;

import lombok.Data;

@Data
public class Result {
    private Integer code; //1是成功，0是失败；
    private String msg; //成功消息或者失败消息；
    private Object data; //放数据；
    //...get,set,toString
    //构造方法；
    public Result(Integer code, String msg, Object data) {
        this.code = code;
        this.msg = msg;
        this.data = data;
    }
    //静态success方法和error方法；
    public static Result success(Object data) {
        return new Result(1, "success", data);
    }

    public static Result success(String msg) {
        return new Result(1, msg, null);
    }

    public static Result success() {return new Result(1, "success", null);}

    public static Result error(String msg) {return new Result(0, msg, null);}
}

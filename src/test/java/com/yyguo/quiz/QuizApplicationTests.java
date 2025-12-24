package com.yyguo.quiz;

import com.yyguo.quiz.mapper.QuestionMapper;
import com.yyguo.quiz.mapper.UserMapper;
import com.yyguo.quiz.model.question.Question;
import com.yyguo.quiz.model.user.User;
import com.yyguo.quiz.utils.JwtUtil;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.Date;
import java.util.List;

@SpringBootTest
class QuizApplicationTests {

    @Autowired
    private UserMapper userMapper;

    @Autowired
    private QuestionMapper questionMapper;

    @Test
    public void testInsertQuestion(){
        Question question = new Question();
        question.setQuestionText("What is the capital of France?");

        question.setAnswer1Text("Paris");
        question.setAnswer1Correct(true);

        question.setAnswer2Text("London");
        question.setAnswer2Correct(false);

        question.setAnswer3Text("Berlin");
        question.setAnswer3Correct(false);

        question.setAnswer4Text("Madrid");
        question.setAnswer4Correct(false);

        question.setIsDelete(0);
        question.setCreateTime(new Date());
        question.setUpdateTime(new Date());

        // 执行插入操作
        int result = questionMapper.insertQuestion(question);
        System.out.println(result);
        System.out.println(question.getId());
    }

    @Test
    public void testDeleteQuestionById(){
        Integer id = 2;
        int result = questionMapper.delQuestionById(id);
        System.out.println(result);
    }

    @Test
    public void testSaveUser(){
//        List<User> userList =userMapper.list();
//        userList.forEach(user -> {
//            System.out.println(user.getId());
//        });
        User user = new User();
        user.setUserName("toms");
        user.setUserPassword("password123");

        user.setUserRole(0);
        user.setIsDelete(0);

        Date now = new Date();
        user.setCreateTime(now);
        user.setUpdateTime(now);
        int result = userMapper.saveUser(user);
        System.out.println(result);
        System.out.println(user.getId());
    }

    @Test
    public void testDeleteUserById(){
        Long id = 1L;
        int result = userMapper.deleteUserById(id);
        System.out.println(result);
    }

    @Test
    public void testQuestionList(){
        List<Question> qlist = questionMapper.getQuestions();
        for (Question q : qlist) {
            System.out.println(q);
        }
    }

    @Test
    public void testJWT(){
        //生成Toekn
        String token = JwtUtil.generateToken("toms");
        System.out.println("generated token:"+token);

        //解析Toekn
        String username = JwtUtil.parseToken(token);
        System.out.println("解析出的用户名：" + username);

    }

}

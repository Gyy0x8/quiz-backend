package com.yyguo.quiz.controller;

import com.yyguo.quiz.model.user.PageBean;
import com.yyguo.quiz.model.Result;
import com.yyguo.quiz.model.user.User;
import com.yyguo.quiz.service.UserService;
import com.yyguo.quiz.utils.JwtUtil;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.util.DigestUtils;
import org.springframework.web.bind.annotation.*;

import java.sql.Date;
import java.util.List;
import java.util.Map;

@RestController
public class UserController {

    @Autowired
    public UserService userService;

//    @PostMapping("/register")
//    public Result addUser(@RequestBody Map<String,String> registerData) {
//        String username = registerData.get("username");
//        String password = registerData.get("password");
//        String checkpassword = registerData.get("checkpassword");
//        if(StringUtils.isAnyBlank(username,password,checkpassword)) {
//            return Result.error("用户名或密码为空");
//        }
//        Result result = userService.saveUser(username, password, checkpassword);
//        return result;
//    }
    @PostMapping("/register")
    //      public Result addUser(String username, String password, String checkpassword)
    public Result register(@RequestBody Map<String, String> registerData){
        String username = registerData.get("username");
        String password = registerData.get("password");
        String checkpassword = registerData.get("checkpassword");

        if (StringUtils.isAnyBlank(username, password, checkpassword)) {
            return Result.error("用户名或密码为空");
        }
        final String role = "0";  //普通用户;
        Result result = userService.saveUser(username, password, checkpassword,role);
        return result;
    }

        @PostMapping("/addUser")
        //public Result addUser(String username, String password, String checkpassword)
        public Result addUser(@RequestBody Map<String, String> userData){
            String username = userData.get("username");
            String password = userData.get("password");
            String checkpassword = userData.get("checkpassword");
            String role = userData.get("userrole");

            if (StringUtils.isAnyBlank(username, password, checkpassword, role)) {
                return Result.error("用户名或密码为空");
            }
            Result result = userService.saveUser(username, password, checkpassword,role);
            return result;
        }

    @GetMapping ("/deleteById")
    public Result deleteUserById(Long id) {
        boolean success = userService.deleteUserById(id);
        if (success) {
            return Result.success("用户已删除");
        }
        return Result.error("用户不存在或已被删除");
    }

    @GetMapping("/deleteByName")
    public Result deleteUser(String username) {
        boolean success = userService.deleteUserByName(username);
        if (success) {
            return Result.success("用户已删除");
        }
        return Result.error("用户不存在或已被删除");
    }

    @GetMapping("/users")
    public Result getPage(@RequestParam(defaultValue="1")Integer page, @RequestParam(defaultValue="5")Integer pageSize){
        PageBean pageBean=userService.page(page, pageSize);
        return Result.success(pageBean);
    }

    @GetMapping("/findUser")
    public Result getUser(String keyword){
        List<User> users=userService.findByName(keyword);
        return Result.success(users);
    }

//    @PostMapping("/updateUser")
//    public Result updateUser(@RequestBody User user) {
//        System.out.println("更新用户数据: " + user);
//        boolean success = userService.updateUser(user);
//        if (success) {
//            return Result.success("用户更新成功");
//        } else {
//            return Result.error("用户更新失败");
//        }
//    }
    @PostMapping("/updateUser")
    public Result updateUser(@RequestBody User user) {
        System.out.println("更新用户数据: " + user);

        boolean success = userService.updateUser(user);
        if (success) {
            return Result.success("用户更新成功");
        } else {
            return Result.error("用户更新失败");
        }
    }

//    @PostMapping("/login")
//    public Result login(@RequestBody Map<String, String> loginData){
//        String username = loginData.get("username");
//        String password = loginData.get("password");
//
//        if (StringUtils.isAnyBlank(username, password)) {
//            return Result.error("用户名或密码为空");
//        }
//
//        User userResult = userService.login(username, password);
//        if(userResult != null) {
//            // 检查用户角色：只有管理员(userRole=1)才能登录管理后台
//            if (userResult.getUserRole() == null || userResult.getUserRole() != 1) {
//                return Result.error("invalid account");
//            }
//
//            Claims claims = Jwts.claims();
//            claims.put("id", userResult.getId());
//            claims.put("username", userResult.getUserName());
//            claims.put("userRole", userResult.getUserRole());
//
//            String token = JwtUtil.generateTokenWithClaims(claims);
//            Result result = Result.success("用户登录成功");
//            result.setData(token);
//            return result;
//        } else {
//            return Result.error("用户登录失败");
//        }
//    }
    @PostMapping("/login")
    public Result login(@RequestBody Map<String, String> loginData){
        String username = loginData.get("username");
        String password = loginData.get("password");
        String loginType = loginData.getOrDefault("loginType", "admin");

        if (StringUtils.isAnyBlank(username, password)) {
            return Result.error("用户名或密码为空");
        }

        User userResult = userService.login(username, password);
        if(userResult != null) {
            // 根据 loginType 判定角色
            if ("admin".equals(loginType)) {
                if (userResult.getUserRole() != 1) {
                    return Result.error("invalid account");
                }
            } else if ("user".equals(loginType)) {
                if (userResult.getUserRole() != 0) {
                    return Result.error("invalid account");
                }
            }

            Claims claims = Jwts.claims();
            claims.put("id", userResult.getId());
            claims.put("username", userResult.getUserName());
            claims.put("userRole", userResult.getUserRole());

            String token = JwtUtil.generateTokenWithClaims(claims);
            Result result = Result.success("用户登录成功");
            result.setData(token);
            return result;
        } else {
            return Result.error("用户登录失败");
        }
    }

//    @Autowired
//    private UserMapper userMapper;
//
//    @RequestMapping("/register")
//    public Result addUser(String username, String password, String checkpassword) {
//        //此处的逻辑代码；
//        if (StringUtils.isAnyBlank(username, password, checkpassword)) {
//            return Result.error("用户名或密码为空");
//        }
//
//        if (!password.equals(checkpassword)) {
//            return Result.error("两次输入的密码不一致");
//        }
//
//        String regex = "^[a-zA-Z0-9]+$";
//        Pattern pattern = Pattern.compile(regex);
//        Matcher matcher = pattern.matcher(username);
//        if (!matcher.matches()) {
//            return Result.error("用户名包含特殊字符");
//        }
//
//        //查询数据库，确定是否已经存在用户名;
//        //to add...
//
//        //对密码进行加密;
//        final String SALT = "com.quiz";
//        String encrptedPassword = DigestUtils.md5DigestAsHex((SALT + password).getBytes());
//
//        User user = new User();
//        user.setUserName(username);
//        user.setUserPassword(encrptedPassword);
//        /**
//         * 注册默认是普通用户，所以userRole设置为0；
//         */
//        user.setUserRole(0);
//        user.setIsDelete(0);
//
//        Date now = new Date();
//        user.setCreateTime(now);
//        user.setUpdateTime(now);
//
//        //4.插入到数据库；
//        int result = userMapper.saveUser(user);
//
//        if (result > 0)
//            return Result.success("新增用户成功");
//        else
//            return Result.error("注册用户失败");
//
//    }
}

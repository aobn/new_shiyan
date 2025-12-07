package com.university.model;

/**
 * 用户基类
 * 作为学生、教师、管理员的父类
 * 
 * @author xxh
 */
public class User {
    
    /** 用户唯一标识 */
    private String userId;
    
    /** 用户名 */
    private String username;
    
    /** 密码 */
    private String password;
    
    /** 电话号码 */
    private String phone;
    
    /** 角色类型：学生、教师、管理员 */
    private String role;
    
    /**
     * 默认构造函数
     */
    public User() {
    }
    
    /**
     * 带参数的构造函数
     * 
     * @param userId 用户ID
     * @param username 用户名
     * @param password 密码
     * @param role 角色
     */
    public User(String userId, String username, String password, String role) {
        this.userId = userId;
        this.username = username;
        this.password = password;
        this.role = role;
    }
    
    /**
     * 用户登录
     * 
     * @param inputPassword 输入的密码
     * @return 是否登录成功
     */
    public boolean login(String inputPassword) {
        if (inputPassword == null || inputPassword.isEmpty()) {
            System.out.println("密码不能为空！");
            return false;
        }
        
        if (this.password.equals(inputPassword)) {
            System.out.println("登录成功！欢迎您，" + username);
            return true;
        } else {
            System.out.println("密码错误！");
            return false;
        }
    }
    
    /**
     * 用户登出
     */
    public void logout() {
        System.out.println("用户 " + username + " 已登出系统");
    }
    
    /**
     * 更新密码
     * 
     * @param oldPassword 旧密码
     * @param newPassword 新密码
     * @return 是否更新成功
     */
    public boolean updatePassword(String oldPassword, String newPassword) {
        if (oldPassword == null || newPassword == null) {
            System.out.println("密码不能为空！");
            return false;
        }
        
        if (!this.password.equals(oldPassword)) {
            System.out.println("原密码错误！");
            return false;
        }
        
        if (newPassword.trim().isEmpty()) {
            System.out.println("新密码不能为空！");
            return false;
        }
        
        this.password = newPassword;
        System.out.println("密码更新成功！");
        return true;
    }
    
    // Getter and Setter methods
    
    public String getUserId() {
        return userId;
    }
    
    public void setUserId(String userId) {
        this.userId = userId;
    }
    
    public String getUsername() {
        return username;
    }
    
    public void setUsername(String username) {
        this.username = username;
    }
    
    public String getPassword() {
        return password;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    @Override
    public String toString() {
        return "User{" +
                "userId='" + userId + '\'' +
                ", username='" + username + '\'' +
                ", role='" + role + '\'' +
                ", phone='" + phone + '\'' +
                '}';
    }
}

package com.university.model;

import java.util.ArrayList;
import java.util.List;

/**
 * 学生类
 * 继承自User类，表示系统中的学生用户
 * 
 * @author xxh
 */
public class Student extends User {
    
    /** 学生唯一标识 */
    private String studentId;
    
    /** 学生姓名 */
    private String name;
    
    /** 所在系别 */
    private String department;
    
    /** 已获总学分 */
    private Double totalCredits;
    
    /** 学生的选课记录列表 */
    private List<Enrollment> enrollments;
    
    /**
     * 默认构造函数
     */
    public Student() {
        super();
        this.totalCredits = 0.0;
        this.enrollments = new ArrayList<>();
    }
    
    /**
     * 带参数的构造函数
     * 
     * @param userId 用户ID
     * @param username 用户名
     * @param password 密码
     * @param studentId 学生ID
     * @param name 学生姓名
     * @param department 所在系别
     */
    public Student(String userId, String username, String password, 
                   String studentId, String name, String department) {
        super(userId, username, password, "学生");
        this.studentId = studentId;
        this.name = name;
        this.department = department;
        this.totalCredits = 0.0;
        this.enrollments = new ArrayList<>();
    }
    
    /**
     * 选报课程
     * 学生根据系统列出的符合条件的课程进行选课
     * 
     * @param enrollment 选课记录对象
     * @return 是否选课成功
     */
    public boolean selectCourse(Enrollment enrollment) {
        if (enrollment == null) {
            System.out.println("选课记录不能为空！");
            return false;
        }
        
        // 检查是否已经选报该课程
        for (Enrollment e : enrollments) {
            if (e.getClassId().equals(enrollment.getClassId())) {
                System.out.println("您已经选报过该课程，不能重复选课！");
                return false;
            }
        }
        
        // 添加选课记录
        enrollments.add(enrollment);
        System.out.println("选课申请已提交，等待教师审核！");
        return true;
    }
    
    /**
     * 查看成绩
     * 学生查看已选课程的成绩信息，包括课程名称、学分和总分
     * 
     * @return 成绩信息列表
     */
    public List<String> viewGrades() {
        List<String> gradeInfoList = new ArrayList<>();
        
        if (enrollments.isEmpty()) {
            System.out.println("您还没有选报任何课程！");
            return gradeInfoList;
        }
        
        System.out.println("========== 学生成绩信息 ==========");
        System.out.println("学生姓名：" + name);
        System.out.println("学号：" + studentId);
        System.out.println("累计学分：" + totalCredits);
        System.out.println("----------------------------------");
        
        for (Enrollment enrollment : enrollments) {
            StringBuilder info = new StringBuilder();
            info.append("课程班级ID：").append(enrollment.getClassId());
            info.append(" | 状态：").append(enrollment.getStatus());
            
            if (enrollment.getGrade() != null) {
                info.append(" | 成绩：").append(enrollment.getGrade());
            } else {
                info.append(" | 成绩：未录入");
            }
            
            System.out.println(info.toString());
            gradeInfoList.add(info.toString());
        }
        
        System.out.println("==================================");
        return gradeInfoList;
    }
    
    /**
     * 修改个人信息
     * 学生可以修改密码、电话号码等个人信息
     * 
     * @param newPassword 新密码
     * @param newPhone 新电话号码
     * @return 是否修改成功
     */
    public boolean updatePersonalInfo(String newPassword, String newPhone) {
        // 验证密码不能为空
        if (newPassword == null || newPassword.trim().isEmpty()) {
            System.out.println("密码不能为空！");
            return false;
        }
        
        // 更新密码
        this.setPassword(newPassword);
        
        // 更新电话号码（可以为空）
        if (newPhone != null && !newPhone.trim().isEmpty()) {
            this.setPhone(newPhone);
        }
        
        System.out.println("个人信息更新成功！");
        return true;
    }
    
    /**
     * 增加学分
     * 当学生通过课程考试后，系统自动调用此方法增加学分
     * 
     * @param credits 要增加的学分
     */
    public void addCredits(Double credits) {
        if (credits != null && credits > 0) {
            this.totalCredits += credits;
            System.out.println("恭喜您！获得 " + credits + " 学分，累计学分：" + totalCredits);
        }
    }
    
    // Getter and Setter methods
    
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public Double getTotalCredits() {
        return totalCredits;
    }
    
    public void setTotalCredits(Double totalCredits) {
        this.totalCredits = totalCredits;
    }
    
    public List<Enrollment> getEnrollments() {
        return enrollments;
    }
    
    public void setEnrollments(List<Enrollment> enrollments) {
        this.enrollments = enrollments;
    }
    
    @Override
    public String toString() {
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", name='" + name + '\'' +
                ", department='" + department + '\'' +
                ", totalCredits=" + totalCredits +
                ", userId='" + getUserId() + '\'' +
                ", username='" + getUsername() + '\'' +
                '}';
    }
}

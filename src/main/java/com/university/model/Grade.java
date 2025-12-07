package com.university.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * 成绩类
 * 表示学生某门课程的成绩信息
 * 
 * @author xxh
 */
public class Grade {
    
    /** 成绩记录唯一标识 */
    private String gradeId;
    
    /** 关联选课记录ID */
    private String enrollmentId;
    
    /** 分数 */
    private Double score;
    
    /** 是否通过 */
    private Boolean isPassed;
    
    /** 录入时间 */
    private String inputTime;
    
    /**
     * 默认构造函数
     */
    public Grade() {
        this.inputTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
    
    /**
     * 带参数的构造函数
     * 
     * @param gradeId 成绩ID
     * @param enrollmentId 选课记录ID
     * @param score 分数
     */
    public Grade(String gradeId, String enrollmentId, Double score) {
        this.gradeId = gradeId;
        this.enrollmentId = enrollmentId;
        this.score = score;
        this.inputTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
        this.isPassed = determinePass();
    }
    
    /**
     * 验证成绩分数
     * 
     * @return 是否验证通过
     */
    public boolean validateScore() {
        if (score == null) {
            System.out.println("成绩不能为空！");
            return false;
        }
        
        if (score < 0 || score > 100) {
            System.out.println("成绩必须在0-100之间！");
            return false;
        }
        
        return true;
    }
    
    /**
     * 判断是否通过
     * 成绩大于等于60分为通过
     * 
     * @return 是否通过
     */
    public boolean determinePass() {
        if (score == null) {
            return false;
        }
        
        this.isPassed = score >= 60.0;
        return this.isPassed;
    }
    
    // Getter and Setter methods
    
    public String getGradeId() {
        return gradeId;
    }
    
    public void setGradeId(String gradeId) {
        this.gradeId = gradeId;
    }
    
    public String getEnrollmentId() {
        return enrollmentId;
    }
    
    public void setEnrollmentId(String enrollmentId) {
        this.enrollmentId = enrollmentId;
    }
    
    public Double getScore() {
        return score;
    }
    
    public void setScore(Double score) {
        this.score = score;
        this.determinePass();
    }
    
    public Boolean getIsPassed() {
        return isPassed;
    }
    
    public void setIsPassed(Boolean isPassed) {
        this.isPassed = isPassed;
    }
    
    public String getInputTime() {
        return inputTime;
    }
    
    public void setInputTime(String inputTime) {
        this.inputTime = inputTime;
    }
    
    @Override
    public String toString() {
        return "Grade{" +
                "gradeId='" + gradeId + '\'' +
                ", enrollmentId='" + enrollmentId + '\'' +
                ", score=" + score +
                ", isPassed=" + isPassed +
                ", inputTime='" + inputTime + '\'' +
                '}';
    }
}

package com.university.model;

import java.util.ArrayList;
import java.util.List;

/**
 * 课程类
 * 表示系统中的课程信息
 * 
 * @author xxh
 */
public class Course {
    
    /** 课程唯一标识 */
    private String courseId;
    
    /** 课程名称 */
    private String courseName;
    
    /** 课程所在系 */
    private String department;
    
    /** 课程学分 */
    private Double credits;
    
    /** 先修课程ID，"public"表示无限制 */
    private String prerequisite;
    
    /** 课程系列 */
    private String series;
    
    /** 该课程的所有班级 */
    private List<Class> classes;
    
    /**
     * 默认构造函数
     */
    public Course() {
        this.classes = new ArrayList<>();
    }
    
    /**
     * 带参数的构造函数
     * 
     * @param courseId 课程ID
     * @param courseName 课程名称
     * @param department 课程所在系
     * @param credits 课程学分
     */
    public Course(String courseId, String courseName, String department, Double credits) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.department = department;
        this.credits = credits;
        this.prerequisite = "public"; // 默认无先修课限制
        this.classes = new ArrayList<>();
    }
    
    /**
     * 完整参数的构造函数
     * 
     * @param courseId 课程ID
     * @param courseName 课程名称
     * @param department 课程所在系
     * @param credits 课程学分
     * @param prerequisite 先修课程ID
     * @param series 课程系列
     */
    public Course(String courseId, String courseName, String department, 
                  Double credits, String prerequisite, String series) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.department = department;
        this.credits = credits;
        this.prerequisite = prerequisite;
        this.series = series;
        this.classes = new ArrayList<>();
    }
    
    /**
     * 验证先修课要求
     * 检查学生是否满足该课程的先修课要求
     * 
     * @param student 学生对象
     * @param allCourses 所有课程列表（用于查询先修课信息）
     * @return 是否满足先修课要求
     */
    public boolean validatePrerequisite(Student student, List<Course> allCourses) {
        // 如果先修课为null或"public"，表示无限制
        if (prerequisite == null || "public".equalsIgnoreCase(prerequisite)) {
            System.out.println("该课程无先修课限制");
            return true;
        }
        
        // 检查学生是否已完成先修课
        List<Enrollment> studentEnrollments = student.getEnrollments();
        
        for (Enrollment enrollment : studentEnrollments) {
            // 查找该选课记录对应的课程
            for (Class classInfo : classes) {
                if (classInfo.getClassId().equals(enrollment.getClassId())) {
                    Course enrolledCourse = findCourseById(classInfo.getCourseId(), allCourses);
                    if (enrolledCourse != null && 
                        enrolledCourse.getCourseId().equals(prerequisite)) {
                        // 检查是否通过了先修课
                        if (enrollment.getGrade() != null && enrollment.getGrade() >= 60) {
                            System.out.println("已满足先修课要求");
                            return true;
                        }
                    }
                }
            }
        }
        
        System.out.println("未满足先修课要求：需要先完成课程 " + prerequisite);
        return false;
    }
    
    /**
     * 验证课程所在系与先修课所在系是否一致
     * 
     * @param prerequisiteCourse 先修课程对象
     * @return 是否验证通过
     */
    public boolean validateDepartment(Course prerequisiteCourse) {
        // 如果先修课为null或"public"，表示无限制
        if (prerequisite == null || "public".equalsIgnoreCase(prerequisite)) {
            return true;
        }
        
        // 检查先修课程对象是否为null
        if (prerequisiteCourse == null) {
            System.out.println("先修课程不存在！");
            return false;
        }
        
        // 验证课程所在系与先修课所在系是否一致
        if (!this.department.equals(prerequisiteCourse.getDepartment())) {
            System.out.println("错误：课程所在系必须与先修课所在系一致！");
            System.out.println("当前课程所在系：" + this.department);
            System.out.println("先修课所在系：" + prerequisiteCourse.getDepartment());
            return false;
        }
        
        System.out.println("课程系别验证通过");
        return true;
    }
    
    /**
     * 判断学生是否可以选报该课程
     * 
     * @param student 学生对象
     * @return 是否可以选报
     */
    public boolean canEnroll(Student student) {
        // 检查课程名称和ID是否为空
        if (courseId == null || courseId.trim().isEmpty() || 
            courseName == null || courseName.trim().isEmpty()) {
            System.out.println("课程信息不完整！");
            return false;
        }
        
        // 检查学生所在系是否匹配，或者该课程是否面向所有系开放
        if (!student.getDepartment().equals(this.department) && 
            !"public".equalsIgnoreCase(prerequisite)) {
            System.out.println("该课程不对您所在的系开放！");
            return false;
        }
        
        return true;
    }
    
    /**
     * 辅助方法：根据课程ID查找课程对象
     * 
     * @param courseId 课程ID
     * @param allCourses 所有课程列表
     * @return 课程对象，未找到返回null
     */
    private Course findCourseById(String courseId, List<Course> allCourses) {
        if (allCourses == null || courseId == null) {
            return null;
        }
        
        for (Course course : allCourses) {
            if (course.getCourseId().equals(courseId)) {
                return course;
            }
        }
        
        return null;
    }
    
    /**
     * 添加班级
     * 
     * @param classInfo 班级对象
     */
    public void addClass(Class classInfo) {
        if (classInfo != null) {
            this.classes.add(classInfo);
        }
    }
    
    // Getter and Setter methods
    
    public String getCourseId() {
        return courseId;
    }
    
    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }
    
    public String getCourseName() {
        return courseName;
    }
    
    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
    
    public String getDepartment() {
        return department;
    }
    
    public void setDepartment(String department) {
        this.department = department;
    }
    
    public Double getCredits() {
        return credits;
    }
    
    public void setCredits(Double credits) {
        this.credits = credits;
    }
    
    public String getPrerequisite() {
        return prerequisite;
    }
    
    public void setPrerequisite(String prerequisite) {
        this.prerequisite = prerequisite;
    }
    
    public String getSeries() {
        return series;
    }
    
    public void setSeries(String series) {
        this.series = series;
    }
    
    public List<Class> getClasses() {
        return classes;
    }
    
    public void setClasses(List<Class> classes) {
        this.classes = classes;
    }
    
    @Override
    public String toString() {
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", department='" + department + '\'' +
                ", credits=" + credits +
                ", prerequisite='" + prerequisite + '\'' +
                ", series='" + series + '\'' +
                '}';
    }
}

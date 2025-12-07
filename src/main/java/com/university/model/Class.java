package com.university.model;

/**
 * 班级类
 * 表示课程的具体上课班级信息
 * 
 * @author xxh
 */
public class Class {
    
    /** 班级唯一标识 */
    private String classId;
    
    /** 关联课程ID */
    private String courseId;
    
    /** 授课教师ID */
    private String teacherId;
    
    /** 上课地点 */
    private String classroom;
    
    /** 上课时间 */
    private String schedule;
    
    /** 最大容量 */
    private Integer maxCapacity;
    
    /**
     * 默认构造函数
     */
    public Class() {
        this.maxCapacity = 50; // 默认最大容量50人
    }
    
    /**
     * 带参数的构造函数
     * 
     * @param classId 班级ID
     * @param courseId 课程ID
     * @param teacherId 教师ID
     * @param classroom 上课地点
     * @param schedule 上课时间
     */
    public Class(String classId, String courseId, String teacherId, 
                 String classroom, String schedule) {
        this.classId = classId;
        this.courseId = courseId;
        this.teacherId = teacherId;
        this.classroom = classroom;
        this.schedule = schedule;
        this.maxCapacity = 50;
    }
    
    /**
     * 验证时间冲突
     * 检查同一教师在同一时间是否有其他课程
     * 
     * @param otherClass 其他班级对象
     * @return 是否存在时间冲突
     */
    public boolean validateTimeConflict(Class otherClass) {
        if (otherClass == null) {
            return false;
        }
        
        // 检查是否是同一个教师
        if (!this.teacherId.equals(otherClass.getTeacherId())) {
            return false; // 不同教师，不存在冲突
        }
        
        // 检查是否是同一个班级（自己）
        if (this.classId != null && this.classId.equals(otherClass.getClassId())) {
            return false; // 同一个班级，不算冲突
        }
        
        // 简化的时间冲突判断（实际应用中需要更复杂的时间解析和比较）
        if (this.schedule != null && this.schedule.equals(otherClass.getSchedule())) {
            System.out.println("时间冲突：教师 " + this.teacherId + 
                             " 在 " + this.schedule + " 已有课程安排！");
            return true;
        }
        
        return false;
    }
    
    // Getter and Setter methods
    
    public String getClassId() {
        return classId;
    }
    
    public void setClassId(String classId) {
        this.classId = classId;
    }
    
    public String getCourseId() {
        return courseId;
    }
    
    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }
    
    public String getTeacherId() {
        return teacherId;
    }
    
    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }
    
    public String getClassroom() {
        return classroom;
    }
    
    public void setClassroom(String classroom) {
        this.classroom = classroom;
    }
    
    public String getSchedule() {
        return schedule;
    }
    
    public void setSchedule(String schedule) {
        this.schedule = schedule;
    }
    
    public Integer getMaxCapacity() {
        return maxCapacity;
    }
    
    public void setMaxCapacity(Integer maxCapacity) {
        this.maxCapacity = maxCapacity;
    }
    
    @Override
    public String toString() {
        return "Class{" +
                "classId='" + classId + '\'' +
                ", courseId='" + courseId + '\'' +
                ", teacherId='" + teacherId + '\'' +
                ", classroom='" + classroom + '\'' +
                ", schedule='" + schedule + '\'' +
                ", maxCapacity=" + maxCapacity +
                '}';
    }
}

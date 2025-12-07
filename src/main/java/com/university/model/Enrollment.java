package com.university.model;

/**
 * 选课记录类
 * 表示学生选课的记录信息
 * 
 * @author xxh
 */
public class Enrollment {
    
    /** 选课记录唯一标识 */
    private String enrollmentId;
    
    /** 学生ID */
    private String studentId;
    
    /** 班级ID */
    private String classId;
    
    /** 选课状态：待接受、已接受、已拒绝 */
    private String status;
    
    /** 成绩 */
    private Double grade;
    
    /** 是否被教师接受 */
    private Boolean isAccepted;
    
    /** 关联的成绩对象 */
    private Grade gradeObject;
    
    // 选课状态常量
    public static final String STATUS_PENDING = "待接受";
    public static final String STATUS_ACCEPTED = "已接受";
    public static final String STATUS_REJECTED = "已拒绝";
    
    /**
     * 默认构造函数
     */
    public Enrollment() {
        this.status = STATUS_PENDING;
        this.isAccepted = false;
    }
    
    /**
     * 带参数的构造函数
     * 
     * @param enrollmentId 选课记录ID
     * @param studentId 学生ID
     * @param classId 班级ID
     */
    public Enrollment(String enrollmentId, String studentId, String classId) {
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.classId = classId;
        this.status = STATUS_PENDING;
        this.isAccepted = false;
    }
    
    /**
     * 完整参数的构造函数
     * 
     * @param enrollmentId 选课记录ID
     * @param studentId 学生ID
     * @param classId 班级ID
     * @param status 选课状态
     */
    public Enrollment(String enrollmentId, String studentId, String classId, String status) {
        this.enrollmentId = enrollmentId;
        this.studentId = studentId;
        this.classId = classId;
        this.status = status;
        this.isAccepted = STATUS_ACCEPTED.equals(status);
    }
    
    /**
     * 教师接受学生选课
     * 
     * @return 是否接受成功
     */
    public boolean acceptEnrollment() {
        if (STATUS_ACCEPTED.equals(this.status)) {
            System.out.println("该选课申请已经被接受过了！");
            return false;
        }
        
        if (STATUS_REJECTED.equals(this.status)) {
            System.out.println("该选课申请已被拒绝，无法再接受！");
            return false;
        }
        
        this.status = STATUS_ACCEPTED;
        this.isAccepted = true;
        System.out.println("选课申请已接受，学生ID：" + studentId);
        return true;
    }
    
    /**
     * 教师拒绝学生选课
     * 
     * @return 是否拒绝成功
     */
    public boolean rejectEnrollment() {
        if (STATUS_ACCEPTED.equals(this.status)) {
            System.out.println("该选课申请已被接受，无法拒绝！");
            return false;
        }
        
        if (STATUS_REJECTED.equals(this.status)) {
            System.out.println("该选课申请已经被拒绝过了！");
            return false;
        }
        
        this.status = STATUS_REJECTED;
        this.isAccepted = false;
        System.out.println("选课申请已拒绝，学生ID：" + studentId);
        return true;
    }
    
    /**
     * 录入成绩
     * 教师为已接受的学生录入成绩
     * 
     * @param score 成绩分数
     * @param student 学生对象（用于更新学分）
     * @param courseCredits 课程学分
     * @return 是否录入成功
     */
    public boolean inputGrade(Double score, Student student, Double courseCredits) {
        // 验证是否已接受该学生的选课
        if (!this.isAccepted || !STATUS_ACCEPTED.equals(this.status)) {
            System.out.println("错误：必须先接受学生选课才能录入成绩！");
            return false;
        }
        
        // 验证成绩格式
        if (score == null) {
            System.out.println("错误：成绩不能为空！");
            return false;
        }
        
        if (score < 0 || score > 100) {
            System.out.println("错误：成绩必须在0-100之间！");
            return false;
        }
        
        // 设置成绩
        this.grade = score;
        
        // 创建成绩对象
        this.gradeObject = new Grade(
            "GRADE_" + this.enrollmentId,
            this.enrollmentId,
            score
        );
        
        // 计算学分
        calculateCredits(student, courseCredits);
        
        System.out.println("成绩录入成功！学生ID：" + studentId + "，成绩：" + score);
        return true;
    }
    
    /**
     * 计算学分
     * 根据成绩判断是否及格，及格则为学生累加学分
     * 
     * @param student 学生对象
     * @param courseCredits 课程学分
     */
    public void calculateCredits(Student student, Double courseCredits) {
        if (this.grade == null) {
            System.out.println("成绩尚未录入，无法计算学分");
            return;
        }
        
        if (courseCredits == null || courseCredits <= 0) {
            System.out.println("课程学分信息不正确");
            return;
        }
        
        // 判断是否及格（成绩大于等于60分）
        if (this.grade >= 60.0) {
            // 为学生添加学分
            if (student != null) {
                student.addCredits(courseCredits);
            }
            
            // 更新成绩对象的通过状态
            if (this.gradeObject != null) {
                this.gradeObject.setIsPassed(true);
            }
        } else {
            System.out.println("成绩未及格（" + this.grade + "分），未获得学分");
            
            // 更新成绩对象的通过状态
            if (this.gradeObject != null) {
                this.gradeObject.setIsPassed(false);
            }
        }
    }
    
    /**
     * 检查选课记录是否有效
     * 
     * @return 是否有效
     */
    public boolean isValid() {
        if (enrollmentId == null || enrollmentId.trim().isEmpty()) {
            System.out.println("选课记录ID不能为空！");
            return false;
        }
        
        if (studentId == null || studentId.trim().isEmpty()) {
            System.out.println("学生ID不能为空！");
            return false;
        }
        
        if (classId == null || classId.trim().isEmpty()) {
            System.out.println("班级ID不能为空！");
            return false;
        }
        
        return true;
    }
    
    // Getter and Setter methods
    
    public String getEnrollmentId() {
        return enrollmentId;
    }
    
    public void setEnrollmentId(String enrollmentId) {
        this.enrollmentId = enrollmentId;
    }
    
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }
    
    public String getClassId() {
        return classId;
    }
    
    public void setClassId(String classId) {
        this.classId = classId;
    }
    
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
        this.isAccepted = STATUS_ACCEPTED.equals(status);
    }
    
    public Double getGrade() {
        return grade;
    }
    
    public void setGrade(Double grade) {
        this.grade = grade;
    }
    
    public Boolean getIsAccepted() {
        return isAccepted;
    }
    
    public void setIsAccepted(Boolean isAccepted) {
        this.isAccepted = isAccepted;
        if (isAccepted) {
            this.status = STATUS_ACCEPTED;
        }
    }
    
    public Grade getGradeObject() {
        return gradeObject;
    }
    
    public void setGradeObject(Grade gradeObject) {
        this.gradeObject = gradeObject;
    }
    
    @Override
    public String toString() {
        return "Enrollment{" +
                "enrollmentId='" + enrollmentId + '\'' +
                ", studentId='" + studentId + '\'' +
                ", classId='" + classId + '\'' +
                ", status='" + status + '\'' +
                ", grade=" + grade +
                ", isAccepted=" + isAccepted +
                '}';
    }
}

# 高校学生成绩管理系统 - Java类实现

## 项目说明

本项目根据设计文档中的类图，将以下3个核心类转换为Java代码：

1. **Student（学生类）** - 表示系统中的学生用户
2. **Course（课程类）** - 表示课程信息
3. **Enrollment（选课类）** - 表示学生的选课记录

## 项目结构

```
src/main/java/com/university/model/
├── User.java           # 用户基类（父类）
├── Student.java        # 学生类 ⭐ 主要实现类
├── Course.java         # 课程类 ⭐ 主要实现类
├── Enrollment.java     # 选课类 ⭐ 主要实现类
├── Grade.java          # 成绩类（辅助类）
└── Class.java          # 班级类（辅助类）
```

## 核心类说明

### 1. Student（学生类）

**继承关系**: `Student extends User`

**主要属性**:
- `studentId`: 学生唯一标识
- `name`: 学生姓名
- `department`: 所在系别
- `totalCredits`: 已获总学分
- `enrollments`: 选课记录列表

**核心方法**:
- `selectCourse(Enrollment)`: 选报课程
  - 验证是否重复选课
  - 创建选课记录
  
- `viewGrades()`: 查看成绩
  - 显示所有选课的成绩信息
  - 包括课程名称、学分和总分
  
- `updatePersonalInfo(String, String)`: 修改个人信息
  - 更新密码和电话号码
  - 验证密码不能为空
  
- `addCredits(Double)`: 增加学分
  - 当学生通过课程考试后自动调用

**业务规则实现**:
- ✅ 不能重复选报已选课程
- ✅ 密码不能为空的验证
- ✅ 自动累加学分功能

### 2. Course（课程类）

**主要属性**:
- `courseId`: 课程唯一标识
- `courseName`: 课程名称
- `department`: 课程所在系
- `credits`: 课程学分
- `prerequisite`: 先修课程ID（"public"表示无限制）
- `series`: 课程系列
- `classes`: 该课程的所有班级列表

**核心方法**:
- `validatePrerequisite(Student, List<Course>)`: 验证先修课要求
  - 检查学生是否完成先修课
  - 支持"public"无限制选项
  
- `validateDepartment(Course)`: 验证课程所在系与先修课所在系是否一致
  - 确保课程系别与先修课系别一致
  - 或者先修课为"public"
  
- `canEnroll(Student)`: 判断学生是否可以选报该课程
  - 验证课程信息完整性
  - 检查学生所在系是否匹配

**业务规则实现**:
- ✅ 课程名称和ID不能为空
- ✅ 课程所在系与先修课所在系一致性验证
- ✅ 先修课要求验证
- ✅ 只能选报本系课程或先修课为"public"的课程

### 3. Enrollment（选课类）

**主要属性**:
- `enrollmentId`: 选课记录唯一标识
- `studentId`: 学生ID
- `classId`: 班级ID
- `status`: 选课状态（待接受/已接受/已拒绝）
- `grade`: 成绩
- `isAccepted`: 是否被教师接受
- `gradeObject`: 关联的成绩对象

**核心方法**:
- `acceptEnrollment()`: 教师接受学生选课
  - 更新选课状态为"已接受"
  - 验证状态转换的合法性
  
- `rejectEnrollment()`: 教师拒绝学生选课
  - 更新选课状态为"已拒绝"
  
- `inputGrade(Double, Student, Double)`: 录入成绩
  - 验证必须先接受学生选课
  - 验证成绩格式（0-100之间）
  - 自动计算学分
  
- `calculateCredits(Student, Double)`: 计算学分
  - 判断成绩是否及格（≥60分）
  - 及格则为学生累加学分
  
- `isValid()`: 检查选课记录是否有效

**业务规则实现**:
- ✅ 必须先接受学生选课才能录入成绩
- ✅ 成绩必须为数字且在0-100之间
- ✅ 成绩≥60分自动判定为通过并计入学分
- ✅ 选课状态流转控制（待接受→已接受/已拒绝）

## 辅助类说明

### User（用户基类）
作为Student、Teacher、Administrator的父类，提供基础的用户功能：
- 用户登录/登出
- 密码更新
- 基本用户信息管理

### Grade（成绩类）
表示学生某门课程的成绩信息：
- 成绩验证（0-100分）
- 及格判定（≥60分）
- 自动记录录入时间

### Class（班级类）
表示课程的具体上课班级信息：
- 时间冲突验证
- 班级容量管理
- 关联课程和教师

## 类之间的关系

```
User (父类)
  └── Student (继承)
  
Student (1) ──────> (*) Enrollment
  
Enrollment (1) ──> (0..1) Grade
  
Enrollment (*) <── (1) Class
  
Class (*) <────── (1) Course
```

## 设计特点

### 1. 面向对象设计原则
- **继承**: Student继承自User，复用基础用户功能
- **封装**: 所有属性使用private修饰，提供getter/setter方法
- **内聚性**: 每个类职责明确，方法与属性高度相关

### 2. 业务逻辑实现
- **数据验证**: 所有关键操作都有数据验证机制
- **状态管理**: Enrollment类实现了完整的状态流转
- **自动计算**: 成绩及格自动累加学分

### 3. 代码规范
- **JavaDoc注释**: 所有类和方法都有详细的文档注释
- **命名规范**: 遵循Java驼峰命名规范
- **异常处理**: 使用返回值和输出提示处理异常情况

## 使用示例

### 示例1: 学生选课流程

```java
// 创建学生
Student student = new Student(
    "U001", "zhangsan", "123456",
    "S001", "张三", "计算机系"
);

// 创建课程
Course course = new Course(
    "C001", "数据结构", "计算机系", 3.0
);

// 创建选课记录
Enrollment enrollment = new Enrollment(
    "E001", "S001", "CLS001"
);

// 学生选课
student.selectCourse(enrollment);
```

### 示例2: 教师录入成绩流程

```java
// 教师接受学生选课
enrollment.acceptEnrollment();

// 录入成绩
boolean success = enrollment.inputGrade(85.0, student, 3.0);

// 如果成绩≥60，学生的totalCredits会自动增加3.0
```

### 示例3: 验证先修课要求

```java
// 创建先修课
Course prerequisiteCourse = new Course(
    "C000", "程序设计基础", "计算机系", 3.0
);

// 创建高级课程，设置先修课
Course advancedCourse = new Course(
    "C001", "数据结构", "计算机系", 3.0, "C000", "核心课程"
);

// 验证课程系别一致性
boolean isValid = advancedCourse.validateDepartment(prerequisiteCourse);

// 验证学生是否满足先修课要求
List<Course> allCourses = new ArrayList<>();
allCourses.add(prerequisiteCourse);
boolean canEnroll = advancedCourse.validatePrerequisite(student, allCourses);
```

## 数据完整性约束实现

### 实体完整性
- ✅ 所有ID字段作为唯一标识
- ✅ 密码不能为空（在updatePassword和updatePersonalInfo中验证）
- ✅ 课程名称和ID不能为空（在canEnroll中验证）

### 参照完整性
- ✅ Enrollment通过studentId和classId关联Student和Class
- ✅ Grade通过enrollmentId关联Enrollment
- ✅ Class通过courseId和teacherId关联Course和Teacher

### 业务完整性
- ✅ 先修课与课程系别一致性（validateDepartment方法）
- ✅ 成绩0-100范围验证（inputGrade方法）
- ✅ 必须先接受才能录入成绩（inputGrade方法）
- ✅ 成绩≥60自动计入学分（calculateCredits方法）

## 编译和运行

### 环境要求
- JDK 8 或更高版本
- 支持Java标准库

### 编译命令
```bash
# 编译所有Java文件
javac -d bin src/main/java/com/university/model/*.java

# 或使用IDE（如IntelliJ IDEA、Eclipse）直接编译
```

### 特性
- ✅ 所有代码无编译错误
- ✅ 完整实现设计文档中的类图要求
- ✅ 符合业务规则和数据完整性约束

## 作者信息

- **作者**: xxh
- **邮箱**: allnotice@qq.com
- **创建时间**: 2025-12-08

## 总结

本实现严格按照设计文档中的类图进行开发，包含：
- ✅ 3个核心类：Student、Course、Enrollment
- ✅ 3个辅助类：User、Grade、Class
- ✅ 完整的业务逻辑实现
- ✅ 数据验证和完整性约束
- ✅ 详细的JavaDoc文档注释
- ✅ 符合Java编码规范

所有代码均已通过编译验证，可以直接使用。

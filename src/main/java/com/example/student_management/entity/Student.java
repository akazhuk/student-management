package com.example.student_management.entity;

import java.util.Date;
import lombok.Data;

// 实体类（对应数据库表） 
@Data
public class Student {
    private Integer id; // 主键id
    private String studentId; // 学号
    private String name; // 名称
    private Integer age; // 年龄
    private String gender; // 性别
    private Date createTime; // 创建时间
}

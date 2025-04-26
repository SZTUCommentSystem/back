package com.homework.function.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.homework.common.annotation.Excel;
import com.homework.common.core.domain.BaseEntity;

/**
 * 学生信息对象 b_student
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public class BStudent extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long studentId;

    /** 班级id */
    @Excel(name = "班级id")
    private Long classId;

    /** 学生姓名 */
    @Excel(name = "学生姓名")
    private String studentName;

    /** 手机号 */
    @Excel(name = "手机号")
    private String studentTel;

    /** 邮箱 */
    @Excel(name = "邮箱")
    private String studentEmail;

    /** 学号 */
    @Excel(name = "学号")
    private String studentNo;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    public void setStudentId(Long studentId) 
    {
        this.studentId = studentId;
    }

    public Long getStudentId() 
    {
        return studentId;
    }
    public void setClassId(Long classId) 
    {
        this.classId = classId;
    }

    public Long getClassId() 
    {
        return classId;
    }
    public void setStudentName(String studentName) 
    {
        this.studentName = studentName;
    }

    public String getStudentName() 
    {
        return studentName;
    }
    public void setStudentTel(String studentTel) 
    {
        this.studentTel = studentTel;
    }

    public String getStudentTel() 
    {
        return studentTel;
    }
    public void setStudentEmail(String studentEmail) 
    {
        this.studentEmail = studentEmail;
    }

    public String getStudentEmail() 
    {
        return studentEmail;
    }
    public void setStudentNo(String studentNo) 
    {
        this.studentNo = studentNo;
    }

    public String getStudentNo() 
    {
        return studentNo;
    }
    public void setUserId(Long userId) 
    {
        this.userId = userId;
    }

    public Long getUserId() 
    {
        return userId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("studentId", getStudentId())
            .append("classId", getClassId())
            .append("studentName", getStudentName())
            .append("studentTel", getStudentTel())
            .append("studentEmail", getStudentEmail())
            .append("studentNo", getStudentNo())
            .append("userId", getUserId())
            .toString();
    }
}

package com.homework.function.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.homework.common.annotation.Excel;
import com.homework.common.core.domain.BaseEntity;

/**
 * 学生作业对象 b_homework_student
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public class BHomeworkStudent extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 作业信息id */
    @Excel(name = "作业信息id")
    private Long homeworkId;

    /** 学生id */
    @Excel(name = "学生id")
    private Long studentId;

    /** 状态 */
    @Excel(name = "状态")
    private String infoState;

    public void setId(Long id) 
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setHomeworkId(Long homeworkId) 
    {
        this.homeworkId = homeworkId;
    }

    public Long getHomeworkId() 
    {
        return homeworkId;
    }
    public void setStudentId(Long studentId) 
    {
        this.studentId = studentId;
    }

    public Long getStudentId() 
    {
        return studentId;
    }
    public void setInfoState(String infoState) 
    {
        this.infoState = infoState;
    }

    public String getInfoState() 
    {
        return infoState;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("homeworkId", getHomeworkId())
            .append("studentId", getStudentId())
            .append("infoState", getInfoState())
            .toString();
    }
}

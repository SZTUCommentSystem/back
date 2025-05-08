package com.homework.function.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.homework.common.annotation.Excel;
import com.homework.common.core.domain.BaseEntity;

/**
 * 班级信息对象 b_class
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public class BClass extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long classId;

    /** 课程id */
    @Excel(name = "课程id")
    private String courseIds;

    /** 班级名称 */
    @Excel(name = "班级名称")
    private String className;

    /** 班级状态 */
    @Excel(name = "班级状态")
    private String classState;

    /** 最近作业截止时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "最近作业截止时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date lastTime;

    /** 平均分 */
    @Excel(name = "平均分")
    private String svgNum;

    public void setClassId(Long classId) 
    {
        this.classId = classId;
    }

    public Long getClassId() 
    {
        return classId;
    }

    public String getCourseIds() {
        return courseIds;
    }

    public void setCourseIds(String courseIds) {
        this.courseIds = courseIds;
    }

    public void setClassName(String className)
    {
        this.className = className;
    }

    public String getClassName() 
    {
        return className;
    }
    public void setClassState(String classState) 
    {
        this.classState = classState;
    }

    public String getClassState() 
    {
        return classState;
    }
    public void setLastTime(Date lastTime) 
    {
        this.lastTime = lastTime;
    }

    public Date getLastTime() 
    {
        return lastTime;
    }
    public void setSvgNum(String svgNum) 
    {
        this.svgNum = svgNum;
    }

    public String getSvgNum() 
    {
        return svgNum;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("classId", getClassId())
            .append("courseIds", getCourseIds())
            .append("className", getClassName())
            .append("classState", getClassState())
            .append("lastTime", getLastTime())
            .append("svgNum", getSvgNum())
            .toString();
    }
}

package com.homework.function.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.homework.common.annotation.Excel;
import com.homework.common.core.domain.BaseEntity;

/**
 * 作业分类对象 b_homework_content
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public class BHomeworkContent extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long homeworkContentId;

    /** 课程id */
    @Excel(name = "课程id")
    private Long courseId;

    /** 作业分类名称 */
    @Excel(name = "作业分类名称")
    private String homeworkContentName;

    public void setHomeworkContentId(Long homeworkContentId) 
    {
        this.homeworkContentId = homeworkContentId;
    }

    public Long getHomeworkContentId() 
    {
        return homeworkContentId;
    }
    public void setCourseId(Long courseId) 
    {
        this.courseId = courseId;
    }

    public Long getCourseId() 
    {
        return courseId;
    }
    public void setHomeworkContentName(String homeworkContentName) 
    {
        this.homeworkContentName = homeworkContentName;
    }

    public String getHomeworkContentName() 
    {
        return homeworkContentName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("homeworkContentId", getHomeworkContentId())
            .append("courseId", getCourseId())
            .append("homeworkContentName", getHomeworkContentName())
            .toString();
    }
}

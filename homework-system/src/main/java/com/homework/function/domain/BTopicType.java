package com.homework.function.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.homework.common.annotation.Excel;
import com.homework.common.core.domain.BaseEntity;

/**
 * 题目类型对象 b_topic_type
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public class BTopicType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long topicTypeId;

    /** 课程id */
    @Excel(name = "课程id")
    private Long courseId;

    /** 章节id */
    @Excel(name = "章节id")
    private Long chapterId;

    /** 类型名称 */
    @Excel(name = "类型名称")
    private String topicTypeName;

    public void setTopicTypeId(Long topicTypeId) 
    {
        this.topicTypeId = topicTypeId;
    }

    public Long getTopicTypeId() 
    {
        return topicTypeId;
    }
    public void setCourseId(Long courseId) 
    {
        this.courseId = courseId;
    }

    public Long getCourseId() 
    {
        return courseId;
    }
    public void setChapterId(Long chapterId) 
    {
        this.chapterId = chapterId;
    }

    public Long getChapterId() 
    {
        return chapterId;
    }
    public void setTopicTypeName(String topicTypeName) 
    {
        this.topicTypeName = topicTypeName;
    }

    public String getTopicTypeName() 
    {
        return topicTypeName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("topicTypeId", getTopicTypeId())
            .append("courseId", getCourseId())
            .append("chapterId", getChapterId())
            .append("topicTypeName", getTopicTypeName())
            .toString();
    }
}

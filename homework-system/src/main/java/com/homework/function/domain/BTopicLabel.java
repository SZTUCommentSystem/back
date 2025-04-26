package com.homework.function.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.homework.common.annotation.Excel;
import com.homework.common.core.domain.BaseEntity;

/**
 * 标签对象 b_topic_label
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public class BTopicLabel extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long topicLabelId;

    /** 课程id */
    @Excel(name = "课程id")
    private Long courseId;

    /** 章节id */
    @Excel(name = "章节id")
    private Long chapterId;

    /** 标签名称 */
    @Excel(name = "标签名称")
    private String topicLabelName;

    public void setTopicLabelId(Long topicLabelId) 
    {
        this.topicLabelId = topicLabelId;
    }

    public Long getTopicLabelId() 
    {
        return topicLabelId;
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
    public void setTopicLabelName(String topicLabelName) 
    {
        this.topicLabelName = topicLabelName;
    }

    public String getTopicLabelName() 
    {
        return topicLabelName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("topicLabelId", getTopicLabelId())
            .append("courseId", getCourseId())
            .append("chapterId", getChapterId())
            .append("topicLabelName", getTopicLabelName())
            .toString();
    }
}

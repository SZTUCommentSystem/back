package com.homework.function.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.homework.common.annotation.Excel;
import com.homework.common.core.domain.BaseEntity;

/**
 * 作业题目批改标语对象 b_topic_student_teacher
 * 
 * @author ruoyi
 * @date 2025-05-23
 */
public class BTopicStudentTeacher extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    /** 学生作业题目id */
    @Excel(name = "学生作业题目id")
    private Long topicStudentId;

    /** 题目id */
    @Excel(name = "题目id")
    private Long topicId;

    /** 评语id */
    @Excel(name = "评语id")
    private Long commentId;

    /** 权重数值 */
    @Excel(name = "权重数值")
    private String weightNum;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setTopicStudentId(Long topicStudentId)
    {
        this.topicStudentId = topicStudentId;
    }

    public Long getTopicStudentId() 
    {
        return topicStudentId;
    }
    public void setTopicId(Long topicId) 
    {
        this.topicId = topicId;
    }

    public Long getTopicId() 
    {
        return topicId;
    }
    public void setCommentId(Long commentId) 
    {
        this.commentId = commentId;
    }

    public Long getCommentId() 
    {
        return commentId;
    }
    public void setWeightNum(String weightNum) 
    {
        this.weightNum = weightNum;
    }

    public String getWeightNum() 
    {
        return weightNum;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("topicStudentId", getTopicStudentId())
            .append("topicId", getTopicId())
            .append("commentId", getCommentId())
            .append("weightNum", getWeightNum())
            .toString();
    }
}

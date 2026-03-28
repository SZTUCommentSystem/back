package com.homework.function.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.homework.common.annotation.Excel;
import com.homework.common.core.domain.BaseEntity;

/**
 * 作业信息对象 b_homework
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public class BHomework extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long homeworkId;

    private Long classId;
    /** 课程id */
    @Excel(name = "课程id")
    private Long courseId;

    /** 标题 */
    @Excel(name = "标题")
    private String homeworkTitle;

    /** 目录id */
    @Excel(name = "目录id")
    private Long homeworkContentId;

    /** 描述 */
    @Excel(name = "描述")
    private String homeworkDescribe;

    /** 题目IDs */
    @Excel(name = "题目IDs")
    private String topicIds;

    /** 截止时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "截止时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date limitTime;

    /** 班级ids */
    @Excel(name = "班级ids")
    private String classIds;

    /** 用户id */
    @Excel(name = "用户id")
    private Long userId;

    /** 开始时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date startTime;

    public Date getStartTime() {
        return startTime;
    }

    public void setStartTime(Date startTime) {
        this.startTime = startTime;
    }

    public Long getClassId() {
        return classId;
    }

    public void setClassId(Long classId) {
        this.classId = classId;
    }

    public void setHomeworkId(Long homeworkId)
    {
        this.homeworkId = homeworkId;
    }

    public Long getHomeworkId() 
    {
        return homeworkId;
    }
    public void setCourseId(Long courseId) 
    {
        this.courseId = courseId;
    }

    public Long getCourseId() 
    {
        return courseId;
    }
    public void setHomeworkTitle(String homeworkTitle) 
    {
        this.homeworkTitle = homeworkTitle;
    }

    public String getHomeworkTitle() 
    {
        return homeworkTitle;
    }
    public void setHomeworkContentId(Long homeworkContentId) 
    {
        this.homeworkContentId = homeworkContentId;
    }

    public Long getHomeworkContentId() 
    {
        return homeworkContentId;
    }
    public void setHomeworkDescribe(String homeworkDescribe) 
    {
        this.homeworkDescribe = homeworkDescribe;
    }

    public String getHomeworkDescribe() 
    {
        return homeworkDescribe;
    }
    public void setTopicIds(String topicIds) 
    {
        this.topicIds = topicIds;
    }

    public String getTopicIds() 
    {
        return topicIds;
    }
    public void setLimitTime(Date limitTime) 
    {
        this.limitTime = limitTime;
    }

    public Date getLimitTime() 
    {
        return limitTime;
    }
    public void setClassIds(String classIds) 
    {
        this.classIds = classIds;
    }

    public String getClassIds() 
    {
        return classIds;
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
            .append("homeworkId", getHomeworkId())
            .append("courseId", getCourseId())
            .append("homeworkTitle", getHomeworkTitle())
            .append("homeworkContentId", getHomeworkContentId())
            .append("homeworkDescribe", getHomeworkDescribe())
            .append("topicIds", getTopicIds())
            .append("limitTime", getLimitTime())
            .append("classIds", getClassIds())
            .append("userId", getUserId())
            .toString();
    }
}

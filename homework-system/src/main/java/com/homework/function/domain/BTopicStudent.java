package com.homework.function.domain;

import com.fasterxml.jackson.annotation.JsonFormat;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.homework.common.annotation.Excel;
import com.homework.common.core.domain.BaseEntity;

import java.util.Date;

/**
 * 学生作业题目对象 b_topic_student
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public class BTopicStudent extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long id;

    /** 学生作业id */
    @Excel(name = "学生作业id")
    private Long homeworkStudentId;

    /** 学生id */
    @Excel(name = "学生id")
    private Long studentId;

    /** 状态 */
    @Excel(name = "状态")
    private String infoState;

    /** 题目id */
    @Excel(name = "题目id")
    private Long topicId;

    /** 回答信息 */
    @Excel(name = "回答信息")
    private String answerInfo;

    /** 得分 */
    @Excel(name = "得分")
    private String infoNum;

    /** 批改信息 */
    @Excel(name = "批改信息")
    private String infoCorrect;

    private String answerUrls;

    /** 回答时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date answerTime;

    public Date getAnswerTime() {
        return answerTime;
    }

    public void setAnswerTime(Date answerTime) {
        this.answerTime = answerTime;
    }

    public String getAnswerUrls() {
        return answerUrls;
    }

    public void setAnswerUrls(String answerUrls) {
        this.answerUrls = answerUrls;
    }

    public void setId(Long id)
    {
        this.id = id;
    }

    public Long getId() 
    {
        return id;
    }
    public void setHomeworkStudentId(Long homeworkStudentId) 
    {
        this.homeworkStudentId = homeworkStudentId;
    }

    public Long getHomeworkStudentId() 
    {
        return homeworkStudentId;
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
    public void setTopicId(Long topicId) 
    {
        this.topicId = topicId;
    }

    public Long getTopicId() 
    {
        return topicId;
    }
    public void setAnswerInfo(String answerInfo) 
    {
        this.answerInfo = answerInfo;
    }

    public String getAnswerInfo() 
    {
        return answerInfo;
    }
    public void setInfoNum(String infoNum) 
    {
        this.infoNum = infoNum;
    }

    public String getInfoNum() 
    {
        return infoNum;
    }
    public void setInfoCorrect(String infoCorrect) 
    {
        this.infoCorrect = infoCorrect;
    }

    public String getInfoCorrect() 
    {
        return infoCorrect;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("id", getId())
            .append("homeworkStudentId", getHomeworkStudentId())
            .append("studentId", getStudentId())
            .append("infoState", getInfoState())
            .append("topicId", getTopicId())
            .append("answerInfo", getAnswerInfo())
            .append("infoNum", getInfoNum())
            .append("infoCorrect", getInfoCorrect())
            .toString();
    }
}

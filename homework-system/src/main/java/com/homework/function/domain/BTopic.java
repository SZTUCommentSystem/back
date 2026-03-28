package com.homework.function.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.homework.common.annotation.Excel;
import com.homework.common.core.domain.BaseEntity;

import java.util.ArrayList;
import java.util.List;

/**
 * 题库信息对象 b_topic
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public class BTopic extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long topicId;

    /** 课程id */
    @Excel(name = "课程id")
    private Long courseId;

    /** 题目类型 */
    @Excel(name = "题目类型")
    private Long topicTypeId;
    private String topicTypeName;
    /** 题目标题 */
    @Excel(name = "题目标题")
    private String topicTitle;

    /** 标签ids */
    @Excel(name = "标签ids")
    private String labelIds;

    /** 评语ids */
    private String commentIds;

    /** 图片 */
    @Excel(name = "图片")
    private String topicUrls;

    /** 题目叙述 */
    @Excel(name = "题目叙述")
    private String topicInfo;

    private String topicAnswerUrls;
    private String topicAnswerInfo;

    /**
     * 是否平均权重【是  否】
     */
    private String isSvg;

    /**
     * 题目分数
     */
    private String topicScore;

    List<BTopicComment> topicComments = new ArrayList<BTopicComment>();

    public List<BTopicComment> getTopicComments() {
        return topicComments;
    }

    public void setTopicComments(List<BTopicComment> topicComments) {
        this.topicComments = topicComments;
    }

    public String getIsSvg() {
        return isSvg;
    }

    public void setIsSvg(String isSvg) {
        this.isSvg = isSvg;
    }

    public String getTopicTypeName() {
        return topicTypeName;
    }

    public void setTopicTypeName(String topicTypeName) {
        this.topicTypeName = topicTypeName;
    }

    public String getTopicScore() {
        return topicScore;
    }

    public void setTopicScore(String topicScore) {
        this.topicScore = topicScore;
    }

    public void setTopicId(Long topicId)
    {
        this.topicId = topicId;
    }

    public Long getTopicId() 
    {
        return topicId;
    }
    public void setCourseId(Long courseId) 
    {
        this.courseId = courseId;
    }

    public Long getCourseId() 
    {
        return courseId;
    }
    public void setTopicTypeId(Long topicTypeId) 
    {
        this.topicTypeId = topicTypeId;
    }

    public Long getTopicTypeId() 
    {
        return topicTypeId;
    }
    public void setTopicTitle(String topicTitle) 
    {
        this.topicTitle = topicTitle;
    }

    public String getTopicTitle() 
    {
        return topicTitle;
    }
    public void setLabelIds(String labelIds) 
    {
        this.labelIds = labelIds;
    }

    public String getLabelIds() 
    {
        return labelIds;
    }
    public void setCommentIds(String commentIds)
    {
        this.commentIds = commentIds;
    }

    public String getCommentIds()
    {
        return commentIds;
    }
    public void setTopicUrls(String topicUrls) 
    {
        this.topicUrls = topicUrls;
    }

    public String getTopicUrls() 
    {
        return topicUrls;
    }
    public void setTopicInfo(String topicInfo) 
    {
        this.topicInfo = topicInfo;
    }

    public String getTopicInfo() 
    {
        return topicInfo;
    }

    public String getTopicAnswerUrls() {
        return topicAnswerUrls;
    }

    public void setTopicAnswerUrls(String topicAnswerUrls) {
        this.topicAnswerUrls = topicAnswerUrls;
    }

    public String getTopicAnswerInfo() {
        return topicAnswerInfo;
    }

    public void setTopicAnswerInfo(String topicAnswerInfo) {
        this.topicAnswerInfo = topicAnswerInfo;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("topicId", getTopicId())
            .append("courseId", getCourseId())
            .append("topicTypeId", getTopicTypeId())
            .append("topicTitle", getTopicTitle())
            .append("labelIds", getLabelIds())
//            .append("commentIds", getCommentIds())
            .append("topicUrls", getTopicUrls())
            .append("topicInfo", getTopicInfo())
            .toString();
    }
}

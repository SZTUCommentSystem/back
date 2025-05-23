package com.homework.function.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.homework.common.annotation.Excel;
import com.homework.common.core.domain.BaseEntity;

/**
 * 评语类型对象 b_comment_type
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public class BCommentType extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long commentTypeId;

    /** 课程id */
    @Excel(name = "课程id")
    private Long courseId;

    /** 上级章节id */
    @Excel(name = "上级id")
    private Long parentId;

    /** 评语类型名称 */
    @Excel(name = "评语类型名称")
    private String commentTypeName;

    public void setCommentTypeId(Long commentTypeId) 
    {
        this.commentTypeId = commentTypeId;
    }

    public Long getCommentTypeId() 
    {
        return commentTypeId;
    }
    public void setCourseId(Long courseId) 
    {
        this.courseId = courseId;
    }

    public Long getCourseId() 
    {
        return courseId;
    }
    public void setCommentTypeName(String commentTypeName) 
    {
        this.commentTypeName = commentTypeName;
    }

    public String getCommentTypeName() 
    {
        return commentTypeName;
    }

    public Long getParentId() {
        return parentId;
    }

    public void setParentId(Long parentId) {
        this.parentId = parentId;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("commentTypeId", getCommentTypeId())
            .append("courseId", getCourseId())
            .append("commentTypeName", getCommentTypeName())
            .toString();
    }
}

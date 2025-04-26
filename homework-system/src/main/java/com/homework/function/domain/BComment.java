package com.homework.function.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.homework.common.annotation.Excel;
import com.homework.common.core.domain.BaseEntity;

/**
 * 评语对象 b_comment
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public class BComment extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long commentId;

    /** 评语类型id */
    @Excel(name = "评语类型id")
    private Long commentTypeId;

    /** 评语名称 */
    @Excel(name = "评语名称")
    private String commentName;

    public void setCommentId(Long commentId) 
    {
        this.commentId = commentId;
    }

    public Long getCommentId() 
    {
        return commentId;
    }
    public void setCommentTypeId(Long commentTypeId) 
    {
        this.commentTypeId = commentTypeId;
    }

    public Long getCommentTypeId() 
    {
        return commentTypeId;
    }
    public void setCommentName(String commentName) 
    {
        this.commentName = commentName;
    }

    public String getCommentName() 
    {
        return commentName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("commentId", getCommentId())
            .append("commentTypeId", getCommentTypeId())
            .append("commentName", getCommentName())
            .toString();
    }
}

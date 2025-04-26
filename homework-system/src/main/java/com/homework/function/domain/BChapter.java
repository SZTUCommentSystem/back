package com.homework.function.domain;

import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.homework.common.annotation.Excel;
import com.homework.common.core.domain.BaseEntity;

/**
 * 章节信息对象 b_chapter
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public class BChapter extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** 主键ID */
    private Long chapterId;

    /** 课程id */
    @Excel(name = "课程id")
    private Long courseId;

    /** 上级章节id */
    @Excel(name = "上级章节id")
    private Long parentId;

    /** 类型名称 */
    @Excel(name = "类型名称")
    private String chapterName;

    public void setChapterId(Long chapterId) 
    {
        this.chapterId = chapterId;
    }

    public Long getChapterId() 
    {
        return chapterId;
    }
    public void setCourseId(Long courseId) 
    {
        this.courseId = courseId;
    }

    public Long getCourseId() 
    {
        return courseId;
    }
    public void setParentId(Long parentId) 
    {
        this.parentId = parentId;
    }

    public Long getParentId() 
    {
        return parentId;
    }
    public void setChapterName(String chapterName) 
    {
        this.chapterName = chapterName;
    }

    public String getChapterName() 
    {
        return chapterName;
    }

    @Override
    public String toString() {
        return new ToStringBuilder(this,ToStringStyle.MULTI_LINE_STYLE)
            .append("chapterId", getChapterId())
            .append("courseId", getCourseId())
            .append("parentId", getParentId())
            .append("chapterName", getChapterName())
            .toString();
    }
}

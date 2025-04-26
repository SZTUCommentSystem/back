package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BHomeworkContent;

/**
 * 作业分类Service接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface IBHomeworkContentService 
{
    /**
     * 查询作业分类
     * 
     * @param homeworkContentId 作业分类主键
     * @return 作业分类
     */
    public BHomeworkContent selectBHomeworkContentByHomeworkContentId(Long homeworkContentId);

    /**
     * 查询作业分类列表
     * 
     * @param bHomeworkContent 作业分类
     * @return 作业分类集合
     */
    public List<BHomeworkContent> selectBHomeworkContentList(BHomeworkContent bHomeworkContent);

    /**
     * 新增作业分类
     * 
     * @param bHomeworkContent 作业分类
     * @return 结果
     */
    public int insertBHomeworkContent(BHomeworkContent bHomeworkContent);

    /**
     * 修改作业分类
     * 
     * @param bHomeworkContent 作业分类
     * @return 结果
     */
    public int updateBHomeworkContent(BHomeworkContent bHomeworkContent);

    /**
     * 批量删除作业分类
     * 
     * @param homeworkContentIds 需要删除的作业分类主键集合
     * @return 结果
     */
    public int deleteBHomeworkContentByHomeworkContentIds(Long[] homeworkContentIds);

    /**
     * 删除作业分类信息
     * 
     * @param homeworkContentId 作业分类主键
     * @return 结果
     */
    public int deleteBHomeworkContentByHomeworkContentId(Long homeworkContentId);
}

package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BHomework;

/**
 * 作业信息Service接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface IBHomeworkService 
{
    /**
     * 查询作业信息
     * 
     * @param homeworkId 作业信息主键
     * @return 作业信息
     */
    public BHomework selectBHomeworkByHomeworkId(Long homeworkId);

    /**
     * 查询作业信息列表
     * 
     * @param bHomework 作业信息
     * @return 作业信息集合
     */
    public List<BHomework> selectBHomeworkList(BHomework bHomework);

    /**
     * 新增作业信息
     * 
     * @param bHomework 作业信息
     * @return 结果
     */
    public int insertBHomework(BHomework bHomework);

    /**
     * 修改作业信息
     * 
     * @param bHomework 作业信息
     * @return 结果
     */
    public int updateBHomework(BHomework bHomework);

    /**
     * 批量删除作业信息
     * 
     * @param homeworkIds 需要删除的作业信息主键集合
     * @return 结果
     */
    public int deleteBHomeworkByHomeworkIds(Long[] homeworkIds);

    /**
     * 删除作业信息信息
     * 
     * @param homeworkId 作业信息主键
     * @return 结果
     */
    public int deleteBHomeworkByHomeworkId(Long homeworkId);

    /**
     * 发布作业
     * @param bHomework
     */
    public void release(BHomework bHomework);

}

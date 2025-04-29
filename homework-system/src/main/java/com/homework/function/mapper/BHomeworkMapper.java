package com.homework.function.mapper;

import java.util.List;
import com.homework.function.domain.BHomework;

/**
 * 作业信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface BHomeworkMapper 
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
     *
     * @param homeworkContentId
     * @return
     */
    public List<BHomework> selectBHomeworkListByHomeworkContentId(Long homeworkContentId);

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
     * 删除作业信息
     * 
     * @param homeworkId 作业信息主键
     * @return 结果
     */
    public int deleteBHomeworkByHomeworkId(Long homeworkId);

    /**
     * 批量删除作业信息
     * 
     * @param homeworkIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBHomeworkByHomeworkIds(Long[] homeworkIds);
}

package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BHomeworkMapper;
import com.homework.function.domain.BHomework;
import com.homework.function.service.IBHomeworkService;

/**
 * 作业信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BHomeworkServiceImpl implements IBHomeworkService 
{
    @Autowired
    private BHomeworkMapper bHomeworkMapper;

    /**
     * 查询作业信息
     * 
     * @param homeworkId 作业信息主键
     * @return 作业信息
     */
    @Override
    public BHomework selectBHomeworkByHomeworkId(Long homeworkId)
    {
        return bHomeworkMapper.selectBHomeworkByHomeworkId(homeworkId);
    }

    /**
     * 查询作业信息列表
     * 
     * @param bHomework 作业信息
     * @return 作业信息
     */
    @Override
    public List<BHomework> selectBHomeworkList(BHomework bHomework)
    {
        return bHomeworkMapper.selectBHomeworkList(bHomework);
    }

    /**
     * 新增作业信息
     * 
     * @param bHomework 作业信息
     * @return 结果
     */
    @Override
    public int insertBHomework(BHomework bHomework)
    {
        return bHomeworkMapper.insertBHomework(bHomework);
    }

    /**
     * 修改作业信息
     * 
     * @param bHomework 作业信息
     * @return 结果
     */
    @Override
    public int updateBHomework(BHomework bHomework)
    {
        return bHomeworkMapper.updateBHomework(bHomework);
    }

    /**
     * 批量删除作业信息
     * 
     * @param homeworkIds 需要删除的作业信息主键
     * @return 结果
     */
    @Override
    public int deleteBHomeworkByHomeworkIds(Long[] homeworkIds)
    {
        return bHomeworkMapper.deleteBHomeworkByHomeworkIds(homeworkIds);
    }

    /**
     * 删除作业信息信息
     * 
     * @param homeworkId 作业信息主键
     * @return 结果
     */
    @Override
    public int deleteBHomeworkByHomeworkId(Long homeworkId)
    {
        return bHomeworkMapper.deleteBHomeworkByHomeworkId(homeworkId);
    }
}

package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BTopicStudentMapper;
import com.homework.function.domain.BTopicStudent;
import com.homework.function.service.IBTopicStudentService;

/**
 * 学生作业题目Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BTopicStudentServiceImpl implements IBTopicStudentService 
{
    @Autowired
    private BTopicStudentMapper bTopicStudentMapper;

    /**
     * 查询学生作业题目
     * 
     * @param id 学生作业题目主键
     * @return 学生作业题目
     */
    @Override
    public BTopicStudent selectBTopicStudentById(Long id)
    {
        return bTopicStudentMapper.selectBTopicStudentById(id);
    }

    /**
     * 查询学生作业题目列表
     * 
     * @param bTopicStudent 学生作业题目
     * @return 学生作业题目
     */
    @Override
    public List<BTopicStudent> selectBTopicStudentList(BTopicStudent bTopicStudent)
    {
        return bTopicStudentMapper.selectBTopicStudentList(bTopicStudent);
    }

    /**
     * 新增学生作业题目
     * 
     * @param bTopicStudent 学生作业题目
     * @return 结果
     */
    @Override
    public int insertBTopicStudent(BTopicStudent bTopicStudent)
    {
        return bTopicStudentMapper.insertBTopicStudent(bTopicStudent);
    }

    /**
     * 修改学生作业题目
     * 
     * @param bTopicStudent 学生作业题目
     * @return 结果
     */
    @Override
    public int updateBTopicStudent(BTopicStudent bTopicStudent)
    {
        return bTopicStudentMapper.updateBTopicStudent(bTopicStudent);
    }

    /**
     * 批量删除学生作业题目
     * 
     * @param ids 需要删除的学生作业题目主键
     * @return 结果
     */
    @Override
    public int deleteBTopicStudentByIds(Long[] ids)
    {
        return bTopicStudentMapper.deleteBTopicStudentByIds(ids);
    }

    /**
     * 删除学生作业题目信息
     * 
     * @param id 学生作业题目主键
     * @return 结果
     */
    @Override
    public int deleteBTopicStudentById(Long id)
    {
        return bTopicStudentMapper.deleteBTopicStudentById(id);
    }
}

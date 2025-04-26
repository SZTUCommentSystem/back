package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BTopicStudent;

/**
 * 学生作业题目Service接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface IBTopicStudentService 
{
    /**
     * 查询学生作业题目
     * 
     * @param id 学生作业题目主键
     * @return 学生作业题目
     */
    public BTopicStudent selectBTopicStudentById(Long id);

    /**
     * 查询学生作业题目列表
     * 
     * @param bTopicStudent 学生作业题目
     * @return 学生作业题目集合
     */
    public List<BTopicStudent> selectBTopicStudentList(BTopicStudent bTopicStudent);

    /**
     * 新增学生作业题目
     * 
     * @param bTopicStudent 学生作业题目
     * @return 结果
     */
    public int insertBTopicStudent(BTopicStudent bTopicStudent);

    /**
     * 修改学生作业题目
     * 
     * @param bTopicStudent 学生作业题目
     * @return 结果
     */
    public int updateBTopicStudent(BTopicStudent bTopicStudent);

    /**
     * 批量删除学生作业题目
     * 
     * @param ids 需要删除的学生作业题目主键集合
     * @return 结果
     */
    public int deleteBTopicStudentByIds(Long[] ids);

    /**
     * 删除学生作业题目信息
     * 
     * @param id 学生作业题目主键
     * @return 结果
     */
    public int deleteBTopicStudentById(Long id);
}

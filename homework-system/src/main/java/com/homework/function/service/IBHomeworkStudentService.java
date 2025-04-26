package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BHomeworkStudent;

/**
 * 学生作业Service接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface IBHomeworkStudentService 
{
    /**
     * 查询学生作业
     * 
     * @param id 学生作业主键
     * @return 学生作业
     */
    public BHomeworkStudent selectBHomeworkStudentById(Long id);

    /**
     * 查询学生作业列表
     * 
     * @param bHomeworkStudent 学生作业
     * @return 学生作业集合
     */
    public List<BHomeworkStudent> selectBHomeworkStudentList(BHomeworkStudent bHomeworkStudent);

    /**
     * 新增学生作业
     * 
     * @param bHomeworkStudent 学生作业
     * @return 结果
     */
    public int insertBHomeworkStudent(BHomeworkStudent bHomeworkStudent);

    /**
     * 修改学生作业
     * 
     * @param bHomeworkStudent 学生作业
     * @return 结果
     */
    public int updateBHomeworkStudent(BHomeworkStudent bHomeworkStudent);

    /**
     * 批量删除学生作业
     * 
     * @param ids 需要删除的学生作业主键集合
     * @return 结果
     */
    public int deleteBHomeworkStudentByIds(Long[] ids);

    /**
     * 删除学生作业信息
     * 
     * @param id 学生作业主键
     * @return 结果
     */
    public int deleteBHomeworkStudentById(Long id);
}

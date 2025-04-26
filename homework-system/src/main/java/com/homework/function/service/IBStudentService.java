package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BStudent;

/**
 * 学生信息Service接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface IBStudentService 
{
    /**
     * 查询学生信息
     * 
     * @param studentId 学生信息主键
     * @return 学生信息
     */
    public BStudent selectBStudentByStudentId(Long studentId);

    /**
     * 查询学生信息列表
     * 
     * @param bStudent 学生信息
     * @return 学生信息集合
     */
    public List<BStudent> selectBStudentList(BStudent bStudent);

    /**
     * 新增学生信息
     * 
     * @param bStudent 学生信息
     * @return 结果
     */
    public int insertBStudent(BStudent bStudent);

    /**
     * 修改学生信息
     * 
     * @param bStudent 学生信息
     * @return 结果
     */
    public int updateBStudent(BStudent bStudent);

    /**
     * 批量删除学生信息
     * 
     * @param studentIds 需要删除的学生信息主键集合
     * @return 结果
     */
    public int deleteBStudentByStudentIds(Long[] studentIds);

    /**
     * 删除学生信息信息
     * 
     * @param studentId 学生信息主键
     * @return 结果
     */
    public int deleteBStudentByStudentId(Long studentId);
}

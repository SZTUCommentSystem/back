package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BStudentMapper;
import com.homework.function.domain.BStudent;
import com.homework.function.service.IBStudentService;

/**
 * 学生信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BStudentServiceImpl implements IBStudentService 
{
    @Autowired
    private BStudentMapper bStudentMapper;

    /**
     * 查询学生信息
     * 
     * @param studentId 学生信息主键
     * @return 学生信息
     */
    @Override
    public BStudent selectBStudentByStudentId(Long studentId)
    {
        return bStudentMapper.selectBStudentByStudentId(studentId);
    }

    /**
     * 查询学生信息列表
     * 
     * @param bStudent 学生信息
     * @return 学生信息
     */
    @Override
    public List<BStudent> selectBStudentList(BStudent bStudent)
    {
        return bStudentMapper.selectBStudentList(bStudent);
    }

    /**
     * 新增学生信息
     * 
     * @param bStudent 学生信息
     * @return 结果
     */
    @Override
    public int insertBStudent(BStudent bStudent)
    {
        return bStudentMapper.insertBStudent(bStudent);
    }

    /**
     * 修改学生信息
     * 
     * @param bStudent 学生信息
     * @return 结果
     */
    @Override
    public int updateBStudent(BStudent bStudent)
    {
        return bStudentMapper.updateBStudent(bStudent);
    }

    /**
     * 批量删除学生信息
     * 
     * @param studentIds 需要删除的学生信息主键
     * @return 结果
     */
    @Override
    public int deleteBStudentByStudentIds(Long[] studentIds)
    {
        return bStudentMapper.deleteBStudentByStudentIds(studentIds);
    }

    /**
     * 删除学生信息信息
     * 
     * @param studentId 学生信息主键
     * @return 结果
     */
    @Override
    public int deleteBStudentByStudentId(Long studentId)
    {
        return bStudentMapper.deleteBStudentByStudentId(studentId);
    }
}

package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BHomeworkStudentMapper;
import com.homework.function.domain.BHomeworkStudent;
import com.homework.function.service.IBHomeworkStudentService;

/**
 * 学生作业Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BHomeworkStudentServiceImpl implements IBHomeworkStudentService 
{
    @Autowired
    private BHomeworkStudentMapper bHomeworkStudentMapper;

    /**
     * 查询学生作业
     * 
     * @param id 学生作业主键
     * @return 学生作业
     */
    @Override
    public BHomeworkStudent selectBHomeworkStudentById(Long id)
    {
        return bHomeworkStudentMapper.selectBHomeworkStudentById(id);
    }

    /**
     * 查询学生作业列表
     * 
     * @param bHomeworkStudent 学生作业
     * @return 学生作业
     */
    @Override
    public List<BHomeworkStudent> selectBHomeworkStudentList(BHomeworkStudent bHomeworkStudent)
    {
        return bHomeworkStudentMapper.selectBHomeworkStudentList(bHomeworkStudent);
    }

    /**
     * 新增学生作业
     * 
     * @param bHomeworkStudent 学生作业
     * @return 结果
     */
    @Override
    public int insertBHomeworkStudent(BHomeworkStudent bHomeworkStudent)
    {
        return bHomeworkStudentMapper.insertBHomeworkStudent(bHomeworkStudent);
    }

    /**
     * 修改学生作业
     * 
     * @param bHomeworkStudent 学生作业
     * @return 结果
     */
    @Override
    public int updateBHomeworkStudent(BHomeworkStudent bHomeworkStudent)
    {
        return bHomeworkStudentMapper.updateBHomeworkStudent(bHomeworkStudent);
    }

    /**
     * 批量删除学生作业
     * 
     * @param ids 需要删除的学生作业主键
     * @return 结果
     */
    @Override
    public int deleteBHomeworkStudentByIds(Long[] ids)
    {
        return bHomeworkStudentMapper.deleteBHomeworkStudentByIds(ids);
    }

    /**
     * 删除学生作业信息
     * 
     * @param id 学生作业主键
     * @return 结果
     */
    @Override
    public int deleteBHomeworkStudentById(Long id)
    {
        return bHomeworkStudentMapper.deleteBHomeworkStudentById(id);
    }
}

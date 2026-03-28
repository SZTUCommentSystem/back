package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BStudentClassMapper;
import com.homework.function.domain.BStudentClass;
import com.homework.function.service.IBStudentClassService;

/**
 * 学生班级信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-05-23
 */
@Service
public class BStudentClassServiceImpl implements IBStudentClassService 
{
    @Autowired
    private BStudentClassMapper bStudentClassMapper;

    /**
     * 查询学生班级信息
     * 
     * @param id 学生班级信息主键
     * @return 学生班级信息
     */
    @Override
    public BStudentClass selectBStudentClassById(Long id)
    {
        return bStudentClassMapper.selectBStudentClassById(id);
    }

    /**
     * 查询学生班级信息列表
     * 
     * @param bStudentClass 学生班级信息
     * @return 学生班级信息
     */
    @Override
    public List<BStudentClass> selectBStudentClassList(BStudentClass bStudentClass)
    {
        return bStudentClassMapper.selectBStudentClassList(bStudentClass);
    }

    /**
     * 新增学生班级信息
     * 
     * @param bStudentClass 学生班级信息
     * @return 结果
     */
    @Override
    public int insertBStudentClass(BStudentClass bStudentClass)
    {
        return bStudentClassMapper.insertBStudentClass(bStudentClass);
    }

    /**
     * 修改学生班级信息
     * 
     * @param bStudentClass 学生班级信息
     * @return 结果
     */
    @Override
    public int updateBStudentClass(BStudentClass bStudentClass)
    {
        return bStudentClassMapper.updateBStudentClass(bStudentClass);
    }

    /**
     * 批量删除学生班级信息
     *
     * @param studentIds 需要删除的学生班级信息主键
     * @return 结果
     */
    @Override
    public int deleteBStudentClassByStudentIds(Long[] studentIds)
    {
        return bStudentClassMapper.deleteBStudentClassByStudentIds(studentIds);
    }

    /**
     * 批量删除学生班级信息
     *
     * @param ids 需要删除的学生班级信息主键
     * @return 结果
     */
    @Override
    public int deleteBStudentClassByIds(Long[] ids)
    {
        return bStudentClassMapper.deleteBStudentClassByIds(ids);
    }



    /**
     * 删除学生班级信息信息
     * 
     * @param studentId 学生班级信息主键
     * @return 结果
     */
    @Override
    public int deleteBStudentClassByStudentId(Long studentId)
    {
        return bStudentClassMapper.deleteBStudentClassByStudentId(studentId);
    }
}

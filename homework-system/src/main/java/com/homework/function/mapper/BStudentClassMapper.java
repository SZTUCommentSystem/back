package com.homework.function.mapper;

import java.util.List;
import com.homework.function.domain.BStudentClass;

/**
 * 学生班级信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-05-23
 */
public interface BStudentClassMapper 
{
    /**
     * 查询学生班级信息
     * 
     * @param studentId 学生班级信息主键
     * @return 学生班级信息
     */
    public BStudentClass selectBStudentClassByStudentId(Long studentId);

    /**
     * 查询学生班级信息列表
     * 
     * @param bStudentClass 学生班级信息
     * @return 学生班级信息集合
     */
    public List<BStudentClass> selectBStudentClassList(BStudentClass bStudentClass);

    /**
     * 新增学生班级信息
     * 
     * @param bStudentClass 学生班级信息
     * @return 结果
     */
    public int insertBStudentClass(BStudentClass bStudentClass);

    /**
     * 修改学生班级信息
     * 
     * @param bStudentClass 学生班级信息
     * @return 结果
     */
    public int updateBStudentClass(BStudentClass bStudentClass);

    /**
     * 删除学生班级信息
     * 
     * @param studentId 学生班级信息主键
     * @return 结果
     */
    public int deleteBStudentClassByStudentId(Long studentId);

    /**
     * 批量删除学生班级信息
     * 
     * @param studentIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBStudentClassByStudentIds(Long[] studentIds);
}

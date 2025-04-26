package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BClass;

/**
 * 班级信息Service接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface IBClassService 
{
    /**
     * 查询班级信息
     * 
     * @param classId 班级信息主键
     * @return 班级信息
     */
    public BClass selectBClassByClassId(Long classId);

    /**
     * 查询班级信息列表
     * 
     * @param bClass 班级信息
     * @return 班级信息集合
     */
    public List<BClass> selectBClassList(BClass bClass);

    /**
     * 新增班级信息
     * 
     * @param bClass 班级信息
     * @return 结果
     */
    public int insertBClass(BClass bClass);

    /**
     * 修改班级信息
     * 
     * @param bClass 班级信息
     * @return 结果
     */
    public int updateBClass(BClass bClass);

    /**
     * 批量删除班级信息
     * 
     * @param classIds 需要删除的班级信息主键集合
     * @return 结果
     */
    public int deleteBClassByClassIds(Long[] classIds);

    /**
     * 删除班级信息信息
     * 
     * @param classId 班级信息主键
     * @return 结果
     */
    public int deleteBClassByClassId(Long classId);
}

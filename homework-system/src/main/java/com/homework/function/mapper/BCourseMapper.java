package com.homework.function.mapper;

import java.util.List;
import com.homework.function.domain.BCourse;

/**
 * 课程Mapper接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface BCourseMapper 
{
    /**
     * 查询课程
     * 
     * @param courseId 课程主键
     * @return 课程
     */
    public BCourse selectBCourseByCourseId(Long courseId);

    /**
     * 查询课程列表
     * 
     * @param bCourse 课程
     * @return 课程集合
     */
    public List<BCourse> selectBCourseList(BCourse bCourse);

    /**
     * 新增课程
     * 
     * @param bCourse 课程
     * @return 结果
     */
    public int insertBCourse(BCourse bCourse);

    /**
     * 修改课程
     * 
     * @param bCourse 课程
     * @return 结果
     */
    public int updateBCourse(BCourse bCourse);

    /**
     * 删除课程
     * 
     * @param courseId 课程主键
     * @return 结果
     */
    public int deleteBCourseByCourseId(Long courseId);

    /**
     * 批量删除课程
     * 
     * @param courseIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBCourseByCourseIds(Long[] courseIds);
}

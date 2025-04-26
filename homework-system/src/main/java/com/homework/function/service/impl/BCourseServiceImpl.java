package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BCourseMapper;
import com.homework.function.domain.BCourse;
import com.homework.function.service.IBCourseService;

/**
 * 课程Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BCourseServiceImpl implements IBCourseService 
{
    @Autowired
    private BCourseMapper bCourseMapper;

    /**
     * 查询课程
     * 
     * @param courseId 课程主键
     * @return 课程
     */
    @Override
    public BCourse selectBCourseByCourseId(Long courseId)
    {
        return bCourseMapper.selectBCourseByCourseId(courseId);
    }

    /**
     * 查询课程列表
     * 
     * @param bCourse 课程
     * @return 课程
     */
    @Override
    public List<BCourse> selectBCourseList(BCourse bCourse)
    {
        return bCourseMapper.selectBCourseList(bCourse);
    }

    /**
     * 新增课程
     * 
     * @param bCourse 课程
     * @return 结果
     */
    @Override
    public int insertBCourse(BCourse bCourse)
    {
        return bCourseMapper.insertBCourse(bCourse);
    }

    /**
     * 修改课程
     * 
     * @param bCourse 课程
     * @return 结果
     */
    @Override
    public int updateBCourse(BCourse bCourse)
    {
        return bCourseMapper.updateBCourse(bCourse);
    }

    /**
     * 批量删除课程
     * 
     * @param courseIds 需要删除的课程主键
     * @return 结果
     */
    @Override
    public int deleteBCourseByCourseIds(Long[] courseIds)
    {
        return bCourseMapper.deleteBCourseByCourseIds(courseIds);
    }

    /**
     * 删除课程信息
     * 
     * @param courseId 课程主键
     * @return 结果
     */
    @Override
    public int deleteBCourseByCourseId(Long courseId)
    {
        return bCourseMapper.deleteBCourseByCourseId(courseId);
    }
}

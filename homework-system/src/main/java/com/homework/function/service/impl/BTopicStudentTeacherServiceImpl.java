package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BTopicStudentTeacherMapper;
import com.homework.function.domain.BTopicStudentTeacher;
import com.homework.function.service.IBTopicStudentTeacherService;

/**
 * 作业题目批改标语Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-05-23
 */
@Service
public class BTopicStudentTeacherServiceImpl implements IBTopicStudentTeacherService 
{
    @Autowired
    private BTopicStudentTeacherMapper bTopicStudentTeacherMapper;

    /**
     * 查询作业题目批改标语
     * 
     * @param id 作业题目批改标语主键
     * @return 作业题目批改标语
     */
    @Override
    public BTopicStudentTeacher selectBTopicStudentTeacherById(Long id)
    {
        return bTopicStudentTeacherMapper.selectBTopicStudentTeacherById(id);
    }

    /**
     * 查询作业题目批改标语列表
     * 
     * @param bTopicStudentTeacher 作业题目批改标语
     * @return 作业题目批改标语
     */
    @Override
    public List<BTopicStudentTeacher> selectBTopicStudentTeacherList(BTopicStudentTeacher bTopicStudentTeacher)
    {
        return bTopicStudentTeacherMapper.selectBTopicStudentTeacherList(bTopicStudentTeacher);
    }

    /**
     * 新增作业题目批改标语
     * 
     * @param bTopicStudentTeacher 作业题目批改标语
     * @return 结果
     */
    @Override
    public int insertBTopicStudentTeacher(BTopicStudentTeacher bTopicStudentTeacher)
    {
        return bTopicStudentTeacherMapper.insertBTopicStudentTeacher(bTopicStudentTeacher);
    }

    /**
     * 修改作业题目批改标语
     * 
     * @param bTopicStudentTeacher 作业题目批改标语
     * @return 结果
     */
    @Override
    public int updateBTopicStudentTeacher(BTopicStudentTeacher bTopicStudentTeacher)
    {
        return bTopicStudentTeacherMapper.updateBTopicStudentTeacher(bTopicStudentTeacher);
    }

    /**
     * 批量删除作业题目批改标语
     *
     * @param topicStudentIds 需要删除的作业题目批改标语主键
     * @return 结果
     */
    @Override
    public int deleteBTopicStudentTeacherByTopicStudentIds(Long[] topicStudentIds)
    {
        return bTopicStudentTeacherMapper.deleteBTopicStudentTeacherByTopicStudentIds(topicStudentIds);
    }

    /**
     * 批量删除作业题目批改标语
     *
     * @param ids 需要删除的作业题目批改标语主键
     * @return 结果
     */
    @Override
    public int deleteBTopicStudentTeacherByIds(Long[] ids)
    {
        return bTopicStudentTeacherMapper.deleteBTopicStudentTeacherByIds(ids);
    }



    /**
     * 删除作业题目批改标语信息
     * 
     * @param topicStudentId 作业题目批改标语主键
     * @return 结果
     */
    @Override
    public int deleteBTopicStudentTeacherByTopicStudentId(Long topicStudentId)
    {
        return bTopicStudentTeacherMapper.deleteBTopicStudentTeacherByTopicStudentId(topicStudentId);
    }
}

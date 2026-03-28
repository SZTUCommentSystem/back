package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BTopicStudentTeacher;

/**
 * 作业题目批改标语Service接口
 * 
 * @author ruoyi
 * @date 2025-05-23
 */
public interface IBTopicStudentTeacherService 
{
    /**
     * 查询作业题目批改标语
     * 
     * @param topicStudentId 作业题目批改标语主键
     * @return 作业题目批改标语
     */
    public BTopicStudentTeacher selectBTopicStudentTeacherById(Long topicStudentId);

    /**
     * 查询作业题目批改标语列表
     * 
     * @param bTopicStudentTeacher 作业题目批改标语
     * @return 作业题目批改标语集合
     */
    public List<BTopicStudentTeacher> selectBTopicStudentTeacherList(BTopicStudentTeacher bTopicStudentTeacher);

    /**
     * 新增作业题目批改标语
     * 
     * @param bTopicStudentTeacher 作业题目批改标语
     * @return 结果
     */
    public int insertBTopicStudentTeacher(BTopicStudentTeacher bTopicStudentTeacher);

    /**
     * 修改作业题目批改标语
     * 
     * @param bTopicStudentTeacher 作业题目批改标语
     * @return 结果
     */
    public int updateBTopicStudentTeacher(BTopicStudentTeacher bTopicStudentTeacher);

    /**
     * 批量删除作业题目批改标语
     *
     * @param topicStudentIds 需要删除的作业题目批改标语主键集合
     * @return 结果
     */
    public int deleteBTopicStudentTeacherByTopicStudentIds(Long[] topicStudentIds);

    /**
     * 批量删除作业题目批改标语
     *
     * @param ids 需要删除的作业题目批改标语主键集合
     * @return 结果
     */
    public int deleteBTopicStudentTeacherByIds(Long[] ids);

    /**
     * 删除作业题目批改标语信息
     * 
     * @param topicStudentId 作业题目批改标语主键
     * @return 结果
     */
    public int deleteBTopicStudentTeacherByTopicStudentId(Long topicStudentId);
}

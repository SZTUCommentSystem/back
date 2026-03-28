package com.homework.function.mapper;

import java.util.List;
import com.homework.function.domain.BTopicStudentTeacher;

/**
 * 作业题目批改标语Mapper接口
 * 
 * @author ruoyi
 * @date 2025-05-23
 */
public interface BTopicStudentTeacherMapper 
{
    /**
     * 查询作业题目批改标语
     *
     * @param topicStudentId 作业题目批改标语主键
     * @return 作业题目批改标语
     */
    public BTopicStudentTeacher selectBTopicStudentTeacherByTopicStudentId(Long topicStudentId);

    /**
     * 查询作业题目批改标语
     *
     * @param id 作业题目批改标语主键
     * @return 作业题目批改标语
     */
    public BTopicStudentTeacher selectBTopicStudentTeacherById(Long id);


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
     * 删除作业题目批改标语
     * 
     * @param topicStudentId 作业题目批改标语主键
     * @return 结果
     */
    public int deleteBTopicStudentTeacherByTopicStudentId(Long topicStudentId);

    /**
     * 批量删除作业题目批改标语
     *
     * @param topicStudentIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBTopicStudentTeacherByTopicStudentIds(Long[] topicStudentIds);

    /**
     * 批量删除作业题目批改标语
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBTopicStudentTeacherByIds(Long[] ids);




}

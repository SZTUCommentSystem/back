package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BTopic;

/**
 * 题库信息Service接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface IBTopicService 
{
    /**
     * 查询题库信息
     * 
     * @param topicId 题库信息主键
     * @return 题库信息
     */
    public BTopic selectBTopicByTopicId(Long topicId);

    /**
     * 查询题库信息列表
     * 
     * @param bTopic 题库信息
     * @return 题库信息集合
     */
    public List<BTopic> selectBTopicList(BTopic bTopic);

    /**
     * 新增题库信息
     * 
     * @param bTopic 题库信息
     * @return 结果
     */
    public void insertBTopic(BTopic bTopic);

    /**
     * 修改题库信息
     * 
     * @param bTopic 题库信息
     * @return 结果
     */
    public int updateBTopic(BTopic bTopic);

    /**
     * 批量删除题库信息
     * 
     * @param topicIds 需要删除的题库信息主键集合
     * @return 结果
     */
    public int deleteBTopicByTopicIds(Long[] topicIds);

    /**
     * 删除题库信息信息
     * 
     * @param topicId 题库信息主键
     * @return 结果
     */
    public int deleteBTopicByTopicId(Long topicId);
}

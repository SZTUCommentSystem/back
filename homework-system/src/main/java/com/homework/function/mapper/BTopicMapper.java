package com.homework.function.mapper;

import java.util.List;
import com.homework.function.domain.BTopic;

/**
 * 题库信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface BTopicMapper 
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
     *
     * @param topicIds
     * @return
     */
    public List<BTopic> selectBTopicListByTopicIds(String topicIds);

    /**
     * 新增题库信息
     * 
     * @param bTopic 题库信息
     * @return 结果
     */
    public int insertBTopic(BTopic bTopic);

    /**
     * 修改题库信息
     * 
     * @param bTopic 题库信息
     * @return 结果
     */
    public int updateBTopic(BTopic bTopic);

    /**
     * 删除题库信息
     * 
     * @param topicId 题库信息主键
     * @return 结果
     */
    public int deleteBTopicByTopicId(Long topicId);

    /**
     * 批量删除题库信息
     * 
     * @param topicIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBTopicByTopicIds(Long[] topicIds);
}

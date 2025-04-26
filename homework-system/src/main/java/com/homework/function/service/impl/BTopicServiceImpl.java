package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BTopicMapper;
import com.homework.function.domain.BTopic;
import com.homework.function.service.IBTopicService;

/**
 * 题库信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BTopicServiceImpl implements IBTopicService 
{
    @Autowired
    private BTopicMapper bTopicMapper;

    /**
     * 查询题库信息
     * 
     * @param topicId 题库信息主键
     * @return 题库信息
     */
    @Override
    public BTopic selectBTopicByTopicId(Long topicId)
    {
        return bTopicMapper.selectBTopicByTopicId(topicId);
    }

    /**
     * 查询题库信息列表
     * 
     * @param bTopic 题库信息
     * @return 题库信息
     */
    @Override
    public List<BTopic> selectBTopicList(BTopic bTopic)
    {
        return bTopicMapper.selectBTopicList(bTopic);
    }

    /**
     * 新增题库信息
     * 
     * @param bTopic 题库信息
     * @return 结果
     */
    @Override
    public int insertBTopic(BTopic bTopic)
    {
        return bTopicMapper.insertBTopic(bTopic);
    }

    /**
     * 修改题库信息
     * 
     * @param bTopic 题库信息
     * @return 结果
     */
    @Override
    public int updateBTopic(BTopic bTopic)
    {
        return bTopicMapper.updateBTopic(bTopic);
    }

    /**
     * 批量删除题库信息
     * 
     * @param topicIds 需要删除的题库信息主键
     * @return 结果
     */
    @Override
    public int deleteBTopicByTopicIds(Long[] topicIds)
    {
        return bTopicMapper.deleteBTopicByTopicIds(topicIds);
    }

    /**
     * 删除题库信息信息
     * 
     * @param topicId 题库信息主键
     * @return 结果
     */
    @Override
    public int deleteBTopicByTopicId(Long topicId)
    {
        return bTopicMapper.deleteBTopicByTopicId(topicId);
    }
}

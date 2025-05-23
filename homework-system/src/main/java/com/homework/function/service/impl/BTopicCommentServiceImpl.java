package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BTopicCommentMapper;
import com.homework.function.domain.BTopicComment;
import com.homework.function.service.IBTopicCommentService;

/**
 * 题目评语中间Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-05-23
 */
@Service
public class BTopicCommentServiceImpl implements IBTopicCommentService 
{
    @Autowired
    private BTopicCommentMapper bTopicCommentMapper;

    /**
     * 查询题目评语中间
     * 
     * @param topicId 题目评语中间主键
     * @return 题目评语中间
     */
    @Override
    public BTopicComment selectBTopicCommentByTopicId(Long topicId)
    {
        return bTopicCommentMapper.selectBTopicCommentByTopicId(topicId);
    }

    /**
     * 查询题目评语中间列表
     * 
     * @param bTopicComment 题目评语中间
     * @return 题目评语中间
     */
    @Override
    public List<BTopicComment> selectBTopicCommentList(BTopicComment bTopicComment)
    {
        return bTopicCommentMapper.selectBTopicCommentList(bTopicComment);
    }

    /**
     * 新增题目评语中间
     * 
     * @param bTopicComment 题目评语中间
     * @return 结果
     */
    @Override
    public int insertBTopicComment(BTopicComment bTopicComment)
    {
        return bTopicCommentMapper.insertBTopicComment(bTopicComment);
    }

    /**
     * 修改题目评语中间
     * 
     * @param bTopicComment 题目评语中间
     * @return 结果
     */
    @Override
    public int updateBTopicComment(BTopicComment bTopicComment)
    {
        return bTopicCommentMapper.updateBTopicComment(bTopicComment);
    }

    /**
     * 批量删除题目评语中间
     * 
     * @param topicIds 需要删除的题目评语中间主键
     * @return 结果
     */
    @Override
    public int deleteBTopicCommentByTopicIds(Long[] topicIds)
    {
        return bTopicCommentMapper.deleteBTopicCommentByTopicIds(topicIds);
    }

    /**
     * 删除题目评语中间信息
     * 
     * @param topicId 题目评语中间主键
     * @return 结果
     */
    @Override
    public int deleteBTopicCommentByTopicId(Long topicId)
    {
        return bTopicCommentMapper.deleteBTopicCommentByTopicId(topicId);
    }
}

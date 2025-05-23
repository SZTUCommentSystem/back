package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BTopicComment;

/**
 * 题目评语中间Service接口
 * 
 * @author ruoyi
 * @date 2025-05-23
 */
public interface IBTopicCommentService 
{
    /**
     * 查询题目评语中间
     * 
     * @param topicId 题目评语中间主键
     * @return 题目评语中间
     */
    public BTopicComment selectBTopicCommentByTopicId(Long topicId);

    /**
     * 查询题目评语中间列表
     * 
     * @param bTopicComment 题目评语中间
     * @return 题目评语中间集合
     */
    public List<BTopicComment> selectBTopicCommentList(BTopicComment bTopicComment);

    /**
     * 新增题目评语中间
     * 
     * @param bTopicComment 题目评语中间
     * @return 结果
     */
    public int insertBTopicComment(BTopicComment bTopicComment);

    /**
     * 修改题目评语中间
     * 
     * @param bTopicComment 题目评语中间
     * @return 结果
     */
    public int updateBTopicComment(BTopicComment bTopicComment);

    /**
     * 批量删除题目评语中间
     * 
     * @param topicIds 需要删除的题目评语中间主键集合
     * @return 结果
     */
    public int deleteBTopicCommentByTopicIds(Long[] topicIds);

    /**
     * 删除题目评语中间信息
     * 
     * @param topicId 题目评语中间主键
     * @return 结果
     */
    public int deleteBTopicCommentByTopicId(Long topicId);
}

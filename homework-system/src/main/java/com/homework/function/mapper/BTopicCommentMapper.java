package com.homework.function.mapper;

import java.util.List;
import com.homework.function.domain.BTopicComment;

/**
 * 题目评语中间Mapper接口
 * 
 * @author ruoyi
 * @date 2025-05-23
 */
public interface BTopicCommentMapper 
{
    /**
     * 查询题目评语中间
     * 
     * @param id 题目评语中间主键
     * @return 题目评语中间
     */
    public BTopicComment selectBTopicCommentById(Long id);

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
     * 删除题目评语中间
     *
     * @param topicId 题目评语中间主键
     */
    public void deleteBTopicCommentByTopicId(Long topicId);

    /**
     * 删除题目评语中间
     *
     * @param id 题目评语中间主键
     * @return 结果
     */
    public int deleteBTopicCommentById(Long id);

    /**
     * 批量删除题目评语中间
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBTopicCommentByIds(Long[] ids);
}

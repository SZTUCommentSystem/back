package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BComment;

/**
 * 评语Service接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface IBCommentService 
{
    /**
     * 查询评语
     * 
     * @param commentId 评语主键
     * @return 评语
     */
    public BComment selectBCommentByCommentId(Long commentId);

    /**
     * 查询评语列表
     * 
     * @param bComment 评语
     * @return 评语集合
     */
    public List<BComment> selectBCommentList(BComment bComment);

    /**
     * 新增评语
     * 
     * @param bComment 评语
     * @return 结果
     */
    public int insertBComment(BComment bComment);

    /**
     * 修改评语
     * 
     * @param bComment 评语
     * @return 结果
     */
    public int updateBComment(BComment bComment);

    /**
     * 批量删除评语
     * 
     * @param commentIds 需要删除的评语主键集合
     * @return 结果
     */
    public int deleteBCommentByCommentIds(Long[] commentIds);

    /**
     * 删除评语信息
     * 
     * @param commentId 评语主键
     * @return 结果
     */
    public int deleteBCommentByCommentId(Long commentId);
}

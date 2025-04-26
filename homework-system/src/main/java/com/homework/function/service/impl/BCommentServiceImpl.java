package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BCommentMapper;
import com.homework.function.domain.BComment;
import com.homework.function.service.IBCommentService;

/**
 * 评语Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BCommentServiceImpl implements IBCommentService 
{
    @Autowired
    private BCommentMapper bCommentMapper;

    /**
     * 查询评语
     * 
     * @param commentId 评语主键
     * @return 评语
     */
    @Override
    public BComment selectBCommentByCommentId(Long commentId)
    {
        return bCommentMapper.selectBCommentByCommentId(commentId);
    }

    /**
     * 查询评语列表
     * 
     * @param bComment 评语
     * @return 评语
     */
    @Override
    public List<BComment> selectBCommentList(BComment bComment)
    {
        return bCommentMapper.selectBCommentList(bComment);
    }

    /**
     * 新增评语
     * 
     * @param bComment 评语
     * @return 结果
     */
    @Override
    public int insertBComment(BComment bComment)
    {
        return bCommentMapper.insertBComment(bComment);
    }

    /**
     * 修改评语
     * 
     * @param bComment 评语
     * @return 结果
     */
    @Override
    public int updateBComment(BComment bComment)
    {
        return bCommentMapper.updateBComment(bComment);
    }

    /**
     * 批量删除评语
     * 
     * @param commentIds 需要删除的评语主键
     * @return 结果
     */
    @Override
    public int deleteBCommentByCommentIds(Long[] commentIds)
    {
        return bCommentMapper.deleteBCommentByCommentIds(commentIds);
    }

    /**
     * 删除评语信息
     * 
     * @param commentId 评语主键
     * @return 结果
     */
    @Override
    public int deleteBCommentByCommentId(Long commentId)
    {
        return bCommentMapper.deleteBCommentByCommentId(commentId);
    }
}

package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BTopicLabelMapper;
import com.homework.function.domain.BTopicLabel;
import com.homework.function.service.IBTopicLabelService;

/**
 * 标签Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BTopicLabelServiceImpl implements IBTopicLabelService 
{
    @Autowired
    private BTopicLabelMapper bTopicLabelMapper;

    /**
     * 查询标签
     * 
     * @param topicLabelId 标签主键
     * @return 标签
     */
    @Override
    public BTopicLabel selectBTopicLabelByTopicLabelId(Long topicLabelId)
    {
        return bTopicLabelMapper.selectBTopicLabelByTopicLabelId(topicLabelId);
    }

    /**
     * 查询标签列表
     * 
     * @param bTopicLabel 标签
     * @return 标签
     */
    @Override
    public List<BTopicLabel> selectBTopicLabelList(BTopicLabel bTopicLabel)
    {
        return bTopicLabelMapper.selectBTopicLabelList(bTopicLabel);
    }

    /**
     * 新增标签
     * 
     * @param bTopicLabel 标签
     * @return 结果
     */
    @Override
    public int insertBTopicLabel(BTopicLabel bTopicLabel)
    {
        return bTopicLabelMapper.insertBTopicLabel(bTopicLabel);
    }

    /**
     * 修改标签
     * 
     * @param bTopicLabel 标签
     * @return 结果
     */
    @Override
    public int updateBTopicLabel(BTopicLabel bTopicLabel)
    {
        return bTopicLabelMapper.updateBTopicLabel(bTopicLabel);
    }

    /**
     * 批量删除标签
     * 
     * @param topicLabelIds 需要删除的标签主键
     * @return 结果
     */
    @Override
    public int deleteBTopicLabelByTopicLabelIds(Long[] topicLabelIds)
    {
        return bTopicLabelMapper.deleteBTopicLabelByTopicLabelIds(topicLabelIds);
    }

    /**
     * 删除标签信息
     * 
     * @param topicLabelId 标签主键
     * @return 结果
     */
    @Override
    public int deleteBTopicLabelByTopicLabelId(Long topicLabelId)
    {
        return bTopicLabelMapper.deleteBTopicLabelByTopicLabelId(topicLabelId);
    }
}

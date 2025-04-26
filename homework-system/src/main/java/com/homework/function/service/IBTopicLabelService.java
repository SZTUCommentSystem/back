package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BTopicLabel;

/**
 * 标签Service接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface IBTopicLabelService 
{
    /**
     * 查询标签
     * 
     * @param topicLabelId 标签主键
     * @return 标签
     */
    public BTopicLabel selectBTopicLabelByTopicLabelId(Long topicLabelId);

    /**
     * 查询标签列表
     * 
     * @param bTopicLabel 标签
     * @return 标签集合
     */
    public List<BTopicLabel> selectBTopicLabelList(BTopicLabel bTopicLabel);

    /**
     * 新增标签
     * 
     * @param bTopicLabel 标签
     * @return 结果
     */
    public int insertBTopicLabel(BTopicLabel bTopicLabel);

    /**
     * 修改标签
     * 
     * @param bTopicLabel 标签
     * @return 结果
     */
    public int updateBTopicLabel(BTopicLabel bTopicLabel);

    /**
     * 批量删除标签
     * 
     * @param topicLabelIds 需要删除的标签主键集合
     * @return 结果
     */
    public int deleteBTopicLabelByTopicLabelIds(Long[] topicLabelIds);

    /**
     * 删除标签信息
     * 
     * @param topicLabelId 标签主键
     * @return 结果
     */
    public int deleteBTopicLabelByTopicLabelId(Long topicLabelId);
}

package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BTopicType;

/**
 * 题目类型Service接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface IBTopicTypeService 
{
    /**
     * 查询题目类型
     * 
     * @param topicTypeId 题目类型主键
     * @return 题目类型
     */
    public BTopicType selectBTopicTypeByTopicTypeId(Long topicTypeId);

    /**
     * 查询题目类型列表
     * 
     * @param bTopicType 题目类型
     * @return 题目类型集合
     */
    public List<BTopicType> selectBTopicTypeList(BTopicType bTopicType);

    /**
     * 新增题目类型
     * 
     * @param bTopicType 题目类型
     * @return 结果
     */
    public int insertBTopicType(BTopicType bTopicType);

    /**
     * 修改题目类型
     * 
     * @param bTopicType 题目类型
     * @return 结果
     */
    public int updateBTopicType(BTopicType bTopicType);

    /**
     * 批量删除题目类型
     * 
     * @param topicTypeIds 需要删除的题目类型主键集合
     * @return 结果
     */
    public int deleteBTopicTypeByTopicTypeIds(Long[] topicTypeIds);

    /**
     * 删除题目类型信息
     * 
     * @param topicTypeId 题目类型主键
     * @return 结果
     */
    public int deleteBTopicTypeByTopicTypeId(Long topicTypeId);
}

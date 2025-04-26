package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BTopicTypeMapper;
import com.homework.function.domain.BTopicType;
import com.homework.function.service.IBTopicTypeService;

/**
 * 题目类型Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BTopicTypeServiceImpl implements IBTopicTypeService 
{
    @Autowired
    private BTopicTypeMapper bTopicTypeMapper;

    /**
     * 查询题目类型
     * 
     * @param topicTypeId 题目类型主键
     * @return 题目类型
     */
    @Override
    public BTopicType selectBTopicTypeByTopicTypeId(Long topicTypeId)
    {
        return bTopicTypeMapper.selectBTopicTypeByTopicTypeId(topicTypeId);
    }

    /**
     * 查询题目类型列表
     * 
     * @param bTopicType 题目类型
     * @return 题目类型
     */
    @Override
    public List<BTopicType> selectBTopicTypeList(BTopicType bTopicType)
    {
        return bTopicTypeMapper.selectBTopicTypeList(bTopicType);
    }

    /**
     * 新增题目类型
     * 
     * @param bTopicType 题目类型
     * @return 结果
     */
    @Override
    public int insertBTopicType(BTopicType bTopicType)
    {
        return bTopicTypeMapper.insertBTopicType(bTopicType);
    }

    /**
     * 修改题目类型
     * 
     * @param bTopicType 题目类型
     * @return 结果
     */
    @Override
    public int updateBTopicType(BTopicType bTopicType)
    {
        return bTopicTypeMapper.updateBTopicType(bTopicType);
    }

    /**
     * 批量删除题目类型
     * 
     * @param topicTypeIds 需要删除的题目类型主键
     * @return 结果
     */
    @Override
    public int deleteBTopicTypeByTopicTypeIds(Long[] topicTypeIds)
    {
        return bTopicTypeMapper.deleteBTopicTypeByTopicTypeIds(topicTypeIds);
    }

    /**
     * 删除题目类型信息
     * 
     * @param topicTypeId 题目类型主键
     * @return 结果
     */
    @Override
    public int deleteBTopicTypeByTopicTypeId(Long topicTypeId)
    {
        return bTopicTypeMapper.deleteBTopicTypeByTopicTypeId(topicTypeId);
    }
}

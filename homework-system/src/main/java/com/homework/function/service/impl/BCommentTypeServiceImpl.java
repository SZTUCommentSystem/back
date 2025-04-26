package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BCommentTypeMapper;
import com.homework.function.domain.BCommentType;
import com.homework.function.service.IBCommentTypeService;

/**
 * 评语类型Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BCommentTypeServiceImpl implements IBCommentTypeService 
{
    @Autowired
    private BCommentTypeMapper bCommentTypeMapper;

    /**
     * 查询评语类型
     * 
     * @param commentTypeId 评语类型主键
     * @return 评语类型
     */
    @Override
    public BCommentType selectBCommentTypeByCommentTypeId(Long commentTypeId)
    {
        return bCommentTypeMapper.selectBCommentTypeByCommentTypeId(commentTypeId);
    }

    /**
     * 查询评语类型列表
     * 
     * @param bCommentType 评语类型
     * @return 评语类型
     */
    @Override
    public List<BCommentType> selectBCommentTypeList(BCommentType bCommentType)
    {
        return bCommentTypeMapper.selectBCommentTypeList(bCommentType);
    }

    /**
     * 新增评语类型
     * 
     * @param bCommentType 评语类型
     * @return 结果
     */
    @Override
    public int insertBCommentType(BCommentType bCommentType)
    {
        return bCommentTypeMapper.insertBCommentType(bCommentType);
    }

    /**
     * 修改评语类型
     * 
     * @param bCommentType 评语类型
     * @return 结果
     */
    @Override
    public int updateBCommentType(BCommentType bCommentType)
    {
        return bCommentTypeMapper.updateBCommentType(bCommentType);
    }

    /**
     * 批量删除评语类型
     * 
     * @param commentTypeIds 需要删除的评语类型主键
     * @return 结果
     */
    @Override
    public int deleteBCommentTypeByCommentTypeIds(Long[] commentTypeIds)
    {
        return bCommentTypeMapper.deleteBCommentTypeByCommentTypeIds(commentTypeIds);
    }

    /**
     * 删除评语类型信息
     * 
     * @param commentTypeId 评语类型主键
     * @return 结果
     */
    @Override
    public int deleteBCommentTypeByCommentTypeId(Long commentTypeId)
    {
        return bCommentTypeMapper.deleteBCommentTypeByCommentTypeId(commentTypeId);
    }
}

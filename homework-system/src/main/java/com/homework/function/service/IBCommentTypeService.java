package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BCommentType;

/**
 * 评语类型Service接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface IBCommentTypeService 
{
    /**
     * 查询评语类型
     * 
     * @param commentTypeId 评语类型主键
     * @return 评语类型
     */
    public BCommentType selectBCommentTypeByCommentTypeId(Long commentTypeId);

    /**
     * 查询评语类型列表
     * 
     * @param bCommentType 评语类型
     * @return 评语类型集合
     */
    public List<BCommentType> selectBCommentTypeList(BCommentType bCommentType);

    /**
     * 新增评语类型
     * 
     * @param bCommentType 评语类型
     * @return 结果
     */
    public int insertBCommentType(BCommentType bCommentType);

    /**
     * 修改评语类型
     * 
     * @param bCommentType 评语类型
     * @return 结果
     */
    public int updateBCommentType(BCommentType bCommentType);

    /**
     * 批量删除评语类型
     * 
     * @param commentTypeIds 需要删除的评语类型主键集合
     * @return 结果
     */
    public int deleteBCommentTypeByCommentTypeIds(Long[] commentTypeIds);

    /**
     * 删除评语类型信息
     * 
     * @param commentTypeId 评语类型主键
     * @return 结果
     */
    public int deleteBCommentTypeByCommentTypeId(Long commentTypeId);
}

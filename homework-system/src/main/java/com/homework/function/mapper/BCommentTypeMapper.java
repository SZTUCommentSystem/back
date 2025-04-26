package com.homework.function.mapper;

import java.util.List;
import com.homework.function.domain.BCommentType;

/**
 * 评语类型Mapper接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface BCommentTypeMapper 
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
     * 删除评语类型
     * 
     * @param commentTypeId 评语类型主键
     * @return 结果
     */
    public int deleteBCommentTypeByCommentTypeId(Long commentTypeId);

    /**
     * 批量删除评语类型
     * 
     * @param commentTypeIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBCommentTypeByCommentTypeIds(Long[] commentTypeIds);
}

package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BClassMapper;
import com.homework.function.domain.BClass;
import com.homework.function.service.IBClassService;

/**
 * 班级信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BClassServiceImpl implements IBClassService 
{
    @Autowired
    private BClassMapper bClassMapper;

    /**
     * 查询班级信息
     * 
     * @param classId 班级信息主键
     * @return 班级信息
     */
    @Override
    public BClass selectBClassByClassId(Long classId)
    {
        return bClassMapper.selectBClassByClassId(classId);
    }

    /**
     * 查询班级信息列表
     * 
     * @param bClass 班级信息
     * @return 班级信息
     */
    @Override
    public List<BClass> selectBClassList(BClass bClass)
    {
        return bClassMapper.selectBClassList(bClass);
    }

    /**
     * 新增班级信息
     * 
     * @param bClass 班级信息
     * @return 结果
     */
    @Override
    public int insertBClass(BClass bClass)
    {
        return bClassMapper.insertBClass(bClass);
    }

    /**
     * 修改班级信息
     * 
     * @param bClass 班级信息
     * @return 结果
     */
    @Override
    public int updateBClass(BClass bClass)
    {
        return bClassMapper.updateBClass(bClass);
    }

    /**
     * 批量删除班级信息
     * 
     * @param classIds 需要删除的班级信息主键
     * @return 结果
     */
    @Override
    public int deleteBClassByClassIds(Long[] classIds)
    {
        return bClassMapper.deleteBClassByClassIds(classIds);
    }

    /**
     * 删除班级信息信息
     * 
     * @param classId 班级信息主键
     * @return 结果
     */
    @Override
    public int deleteBClassByClassId(Long classId)
    {
        return bClassMapper.deleteBClassByClassId(classId);
    }
}

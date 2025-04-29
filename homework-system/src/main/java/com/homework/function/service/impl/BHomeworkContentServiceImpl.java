package com.homework.function.service.impl;

import java.util.List;

import com.homework.function.mapper.BHomeworkMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BHomeworkContentMapper;
import com.homework.function.domain.BHomeworkContent;
import com.homework.function.service.IBHomeworkContentService;

/**
 * 作业分类Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BHomeworkContentServiceImpl implements IBHomeworkContentService 
{
    @Autowired
    private BHomeworkContentMapper bHomeworkContentMapper;

    /**
     * 查询作业分类
     * 
     * @param homeworkContentId 作业分类主键
     * @return 作业分类
     */
    @Override
    public BHomeworkContent selectBHomeworkContentByHomeworkContentId(Long homeworkContentId)
    {
        return bHomeworkContentMapper.selectBHomeworkContentByHomeworkContentId(homeworkContentId);
    }

    @Autowired
    private BHomeworkMapper bHomeworkMapper;
    /**
     * 查询作业分类列表
     * 
     * @param bHomeworkContent 作业分类
     * @return 作业分类
     */
    @Override
    public List<BHomeworkContent> selectBHomeworkContentList(BHomeworkContent bHomeworkContent)
    {
        List<BHomeworkContent> bHomeworkContents = bHomeworkContentMapper.selectBHomeworkContentList(bHomeworkContent);
        for (BHomeworkContent homeworkContent:bHomeworkContents) {
            homeworkContent.setHomeworkList(bHomeworkMapper.selectBHomeworkListByHomeworkContentId(homeworkContent.getHomeworkContentId()));
        }
        return bHomeworkContentMapper.selectBHomeworkContentList(bHomeworkContent);
    }

    /**
     * 新增作业分类
     * 
     * @param bHomeworkContent 作业分类
     * @return 结果
     */
    @Override
    public int insertBHomeworkContent(BHomeworkContent bHomeworkContent)
    {
        return bHomeworkContentMapper.insertBHomeworkContent(bHomeworkContent);
    }

    /**
     * 修改作业分类
     * 
     * @param bHomeworkContent 作业分类
     * @return 结果
     */
    @Override
    public int updateBHomeworkContent(BHomeworkContent bHomeworkContent)
    {
        return bHomeworkContentMapper.updateBHomeworkContent(bHomeworkContent);
    }

    /**
     * 批量删除作业分类
     * 
     * @param homeworkContentIds 需要删除的作业分类主键
     * @return 结果
     */
    @Override
    public int deleteBHomeworkContentByHomeworkContentIds(Long[] homeworkContentIds)
    {
        return bHomeworkContentMapper.deleteBHomeworkContentByHomeworkContentIds(homeworkContentIds);
    }

    /**
     * 删除作业分类信息
     * 
     * @param homeworkContentId 作业分类主键
     * @return 结果
     */
    @Override
    public int deleteBHomeworkContentByHomeworkContentId(Long homeworkContentId)
    {
        return bHomeworkContentMapper.deleteBHomeworkContentByHomeworkContentId(homeworkContentId);
    }
}

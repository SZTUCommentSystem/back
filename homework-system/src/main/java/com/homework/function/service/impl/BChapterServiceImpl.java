package com.homework.function.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BChapterMapper;
import com.homework.function.domain.BChapter;
import com.homework.function.service.IBChapterService;

/**
 * 章节信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BChapterServiceImpl implements IBChapterService 
{
    @Autowired
    private BChapterMapper bChapterMapper;

    /**
     * 查询章节信息
     * 
     * @param chapterId 章节信息主键
     * @return 章节信息
     */
    @Override
    public BChapter selectBChapterByChapterId(Long chapterId)
    {
        return bChapterMapper.selectBChapterByChapterId(chapterId);
    }

    /**
     * 查询章节信息列表
     * 
     * @param bChapter 章节信息
     * @return 章节信息
     */
    @Override
    public List<BChapter> selectBChapterList(BChapter bChapter)
    {
        return bChapterMapper.selectBChapterList(bChapter);
    }

    /**
     * 新增章节信息
     * 
     * @param bChapter 章节信息
     * @return 结果
     */
    @Override
    public int insertBChapter(BChapter bChapter)
    {
        return bChapterMapper.insertBChapter(bChapter);
    }

    /**
     * 修改章节信息
     * 
     * @param bChapter 章节信息
     * @return 结果
     */
    @Override
    public int updateBChapter(BChapter bChapter)
    {
        return bChapterMapper.updateBChapter(bChapter);
    }

    /**
     * 批量删除章节信息
     * 
     * @param chapterIds 需要删除的章节信息主键
     * @return 结果
     */
    @Override
    public int deleteBChapterByChapterIds(Long[] chapterIds)
    {
        return bChapterMapper.deleteBChapterByChapterIds(chapterIds);
    }

    /**
     * 删除章节信息信息
     * 
     * @param chapterId 章节信息主键
     * @return 结果
     */
    @Override
    public int deleteBChapterByChapterId(Long chapterId)
    {
        return bChapterMapper.deleteBChapterByChapterId(chapterId);
    }
}

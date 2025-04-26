package com.homework.function.service;

import java.util.List;
import com.homework.function.domain.BChapter;

/**
 * 章节信息Service接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface IBChapterService 
{
    /**
     * 查询章节信息
     * 
     * @param chapterId 章节信息主键
     * @return 章节信息
     */
    public BChapter selectBChapterByChapterId(Long chapterId);

    /**
     * 查询章节信息列表
     * 
     * @param bChapter 章节信息
     * @return 章节信息集合
     */
    public List<BChapter> selectBChapterList(BChapter bChapter);

    /**
     * 新增章节信息
     * 
     * @param bChapter 章节信息
     * @return 结果
     */
    public int insertBChapter(BChapter bChapter);

    /**
     * 修改章节信息
     * 
     * @param bChapter 章节信息
     * @return 结果
     */
    public int updateBChapter(BChapter bChapter);

    /**
     * 批量删除章节信息
     * 
     * @param chapterIds 需要删除的章节信息主键集合
     * @return 结果
     */
    public int deleteBChapterByChapterIds(Long[] chapterIds);

    /**
     * 删除章节信息信息
     * 
     * @param chapterId 章节信息主键
     * @return 结果
     */
    public int deleteBChapterByChapterId(Long chapterId);
}

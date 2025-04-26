package com.homework.function.mapper;

import java.util.List;
import com.homework.function.domain.BChapter;

/**
 * 章节信息Mapper接口
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
public interface BChapterMapper 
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
     * 删除章节信息
     * 
     * @param chapterId 章节信息主键
     * @return 结果
     */
    public int deleteBChapterByChapterId(Long chapterId);

    /**
     * 批量删除章节信息
     * 
     * @param chapterIds 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteBChapterByChapterIds(Long[] chapterIds);
}

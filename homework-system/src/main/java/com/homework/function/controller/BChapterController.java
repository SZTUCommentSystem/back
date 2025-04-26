package com.homework.function.controller;

import java.util.List;
import javax.servlet.http.HttpServletResponse;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.homework.common.annotation.Log;
import com.homework.common.core.controller.BaseController;
import com.homework.common.core.domain.AjaxResult;
import com.homework.common.enums.BusinessType;
import com.homework.function.domain.BChapter;
import com.homework.function.service.IBChapterService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 章节信息Controller
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@RestController
@RequestMapping("/function/chapter")
public class BChapterController extends BaseController
{
    @Autowired
    private IBChapterService bChapterService;

    /**
     * 查询章节信息列表
     */
    @PreAuthorize("@ss.hasPermi('function:chapter:list')")
    @GetMapping("/list")
    public TableDataInfo list(BChapter bChapter)
    {
        startPage();
        List<BChapter> list = bChapterService.selectBChapterList(bChapter);
        return getDataTable(list);
    }

    /**
     * 导出章节信息列表
     */
    @PreAuthorize("@ss.hasPermi('function:chapter:export')")
    @Log(title = "章节信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BChapter bChapter)
    {
        List<BChapter> list = bChapterService.selectBChapterList(bChapter);
        ExcelUtil<BChapter> util = new ExcelUtil<BChapter>(BChapter.class);
        util.exportExcel(response, list, "章节信息数据");
    }

    /**
     * 获取章节信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:chapter:query')")
    @GetMapping(value = "/{chapterId}")
    public AjaxResult getInfo(@PathVariable("chapterId") Long chapterId)
    {
        return success(bChapterService.selectBChapterByChapterId(chapterId));
    }

    /**
     * 新增章节信息
     */
    @PreAuthorize("@ss.hasPermi('function:chapter:add')")
    @Log(title = "章节信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BChapter bChapter)
    {
        return toAjax(bChapterService.insertBChapter(bChapter));
    }

    /**
     * 修改章节信息
     */
    @PreAuthorize("@ss.hasPermi('function:chapter:edit')")
    @Log(title = "章节信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BChapter bChapter)
    {
        return toAjax(bChapterService.updateBChapter(bChapter));
    }

    /**
     * 删除章节信息
     */
    @PreAuthorize("@ss.hasPermi('function:chapter:remove')")
    @Log(title = "章节信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{chapterIds}")
    public AjaxResult remove(@PathVariable Long[] chapterIds)
    {
        return toAjax(bChapterService.deleteBChapterByChapterIds(chapterIds));
    }
}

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
import com.homework.function.domain.BHomeworkContent;
import com.homework.function.service.IBHomeworkContentService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 作业分类Controller
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@RestController
@RequestMapping("/function/homeworkcontent")
public class BHomeworkContentController extends BaseController
{
    @Autowired
    private IBHomeworkContentService bHomeworkContentService;

    /**
     * 查询作业分类列表
     */
    @PreAuthorize("@ss.hasPermi('function:homeworkcontent:list')")
    @GetMapping("/list")
    public TableDataInfo list(BHomeworkContent bHomeworkContent)
    {
        startPage();
        List<BHomeworkContent> list = bHomeworkContentService.selectBHomeworkContentList(bHomeworkContent);
        return getDataTable(list);
    }

    /**
     * 导出作业分类列表
     */
    @PreAuthorize("@ss.hasPermi('function:homeworkcontent:export')")
    @Log(title = "作业分类", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BHomeworkContent bHomeworkContent)
    {
        List<BHomeworkContent> list = bHomeworkContentService.selectBHomeworkContentList(bHomeworkContent);
        ExcelUtil<BHomeworkContent> util = new ExcelUtil<BHomeworkContent>(BHomeworkContent.class);
        util.exportExcel(response, list, "作业分类数据");
    }

    /**
     * 获取作业分类详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:homeworkcontent:query')")
    @GetMapping(value = "/{homeworkContentId}")
    public AjaxResult getInfo(@PathVariable("homeworkContentId") Long homeworkContentId)
    {
        return success(bHomeworkContentService.selectBHomeworkContentByHomeworkContentId(homeworkContentId));
    }

    /**
     * 新增作业分类
     */
    @PreAuthorize("@ss.hasPermi('function:homeworkcontent:add')")
    @Log(title = "作业分类", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BHomeworkContent bHomeworkContent)
    {
        return toAjax(bHomeworkContentService.insertBHomeworkContent(bHomeworkContent));
    }

    /**
     * 修改作业分类
     */
    @PreAuthorize("@ss.hasPermi('function:homeworkcontent:edit')")
    @Log(title = "作业分类", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BHomeworkContent bHomeworkContent)
    {
        return toAjax(bHomeworkContentService.updateBHomeworkContent(bHomeworkContent));
    }

    /**
     * 删除作业分类
     */
    @PreAuthorize("@ss.hasPermi('function:homeworkcontent:remove')")
    @Log(title = "作业分类", businessType = BusinessType.DELETE)
	@DeleteMapping("/{homeworkContentIds}")
    public AjaxResult remove(@PathVariable Long[] homeworkContentIds)
    {
        return toAjax(bHomeworkContentService.deleteBHomeworkContentByHomeworkContentIds(homeworkContentIds));
    }
}

package com.homework.function.controller;

import java.util.Date;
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
import com.homework.function.domain.BHomework;
import com.homework.function.service.IBHomeworkService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 作业信息Controller
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@RestController
@RequestMapping("/function/homework")
public class BHomeworkController extends BaseController
{
    @Autowired
    private IBHomeworkService bHomeworkService;

    /**
     * 查询作业信息列表
     */
    @PreAuthorize("@ss.hasPermi('function:homework:list')")
    @GetMapping("/list")
    public TableDataInfo list(BHomework bHomework)
    {
        startPage();
        List<BHomework> list = bHomeworkService.selectBHomeworkList(bHomework);
        return getDataTable(list);
    }

    /**
     * 发布作业
     * @param bHomework
     * @return
     */
    @GetMapping("/release")
    public AjaxResult release(BHomework bHomework)
    {
        bHomeworkService.release(bHomework);
        return success();
    }

    /**
     * 导出作业信息列表
     */
    @PreAuthorize("@ss.hasPermi('function:homework:export')")
    @Log(title = "作业信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BHomework bHomework)
    {
        List<BHomework> list = bHomeworkService.selectBHomeworkList(bHomework);
        ExcelUtil<BHomework> util = new ExcelUtil<BHomework>(BHomework.class);
        util.exportExcel(response, list, "作业信息数据");
    }

    /**
     * 获取作业信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:homework:query')")
    @GetMapping(value = "/{homeworkId}")
    public AjaxResult getInfo(@PathVariable("homeworkId") Long homeworkId)
    {
        return success(bHomeworkService.selectBHomeworkByHomeworkId(homeworkId));
    }

    /**
     * 新增作业信息
     */
    @PreAuthorize("@ss.hasPermi('function:homework:add')")
    @Log(title = "作业信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BHomework bHomework)
    {
        bHomework.setCreateTime(new Date());
        return toAjax(bHomeworkService.insertBHomework(bHomework));
    }

    /**
     * 修改作业信息
     */
    @PreAuthorize("@ss.hasPermi('function:homework:edit')")
    @Log(title = "作业信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BHomework bHomework)
    {
        bHomework.setUpdateTime(new Date());
        return toAjax(bHomeworkService.updateBHomework(bHomework));
    }

    /**
     * 删除作业信息
     */
    @PreAuthorize("@ss.hasPermi('function:homework:remove')")
    @Log(title = "作业信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{homeworkIds}")
    public AjaxResult remove(@PathVariable Long[] homeworkIds)
    {
        return toAjax(bHomeworkService.deleteBHomeworkByHomeworkIds(homeworkIds));
    }
}

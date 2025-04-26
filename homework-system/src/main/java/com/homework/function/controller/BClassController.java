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
import com.homework.function.domain.BClass;
import com.homework.function.service.IBClassService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 班级信息Controller
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@RestController
@RequestMapping("/function/bclass")
public class BClassController extends BaseController
{
    @Autowired
    private IBClassService bClassService;

    /**
     * 查询班级信息列表
     */
    @PreAuthorize("@ss.hasPermi('function:bclass:list')")
    @GetMapping("/list")
    public TableDataInfo list(BClass bClass)
    {
        startPage();
        List<BClass> list = bClassService.selectBClassList(bClass);
        return getDataTable(list);
    }

    /**
     * 导出班级信息列表
     */
    @PreAuthorize("@ss.hasPermi('function:bclass:export')")
    @Log(title = "班级信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BClass bClass)
    {
        List<BClass> list = bClassService.selectBClassList(bClass);
        ExcelUtil<BClass> util = new ExcelUtil<BClass>(BClass.class);
        util.exportExcel(response, list, "班级信息数据");
    }

    /**
     * 获取班级信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:bclass:query')")
    @GetMapping(value = "/{classId}")
    public AjaxResult getInfo(@PathVariable("classId") Long classId)
    {
        return success(bClassService.selectBClassByClassId(classId));
    }

    /**
     * 新增班级信息
     */
    @PreAuthorize("@ss.hasPermi('function:bclass:add')")
    @Log(title = "班级信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BClass bClass)
    {
        return toAjax(bClassService.insertBClass(bClass));
    }

    /**
     * 修改班级信息
     */
    @PreAuthorize("@ss.hasPermi('function:bclass:edit')")
    @Log(title = "班级信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BClass bClass)
    {
        return toAjax(bClassService.updateBClass(bClass));
    }

    /**
     * 删除班级信息
     */
    @PreAuthorize("@ss.hasPermi('function:bclass:remove')")
    @Log(title = "班级信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{classIds}")
    public AjaxResult remove(@PathVariable Long[] classIds)
    {
        return toAjax(bClassService.deleteBClassByClassIds(classIds));
    }
}

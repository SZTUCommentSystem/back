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
import com.homework.function.domain.BCommentType;
import com.homework.function.service.IBCommentTypeService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 评语类型Controller
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@RestController
@RequestMapping("/function/type")
public class BCommentTypeController extends BaseController
{
    @Autowired
    private IBCommentTypeService bCommentTypeService;

    /**
     * 查询评语类型列表
     */
    @PreAuthorize("@ss.hasPermi('function:type:list')")
    @GetMapping("/list")
    public TableDataInfo list(BCommentType bCommentType)
    {
        startPage();
        List<BCommentType> list = bCommentTypeService.selectBCommentTypeList(bCommentType);
        return getDataTable(list);
    }

    /**
     * 导出评语类型列表
     */
    @PreAuthorize("@ss.hasPermi('function:type:export')")
    @Log(title = "评语类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BCommentType bCommentType)
    {
        List<BCommentType> list = bCommentTypeService.selectBCommentTypeList(bCommentType);
        ExcelUtil<BCommentType> util = new ExcelUtil<BCommentType>(BCommentType.class);
        util.exportExcel(response, list, "评语类型数据");
    }

    /**
     * 获取评语类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:type:query')")
    @GetMapping(value = "/{commentTypeId}")
    public AjaxResult getInfo(@PathVariable("commentTypeId") Long commentTypeId)
    {
        return success(bCommentTypeService.selectBCommentTypeByCommentTypeId(commentTypeId));
    }

    /**
     * 新增评语类型
     */
    @PreAuthorize("@ss.hasPermi('function:type:add')")
    @Log(title = "评语类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BCommentType bCommentType)
    {
        return toAjax(bCommentTypeService.insertBCommentType(bCommentType));
    }

    /**
     * 修改评语类型
     */
    @PreAuthorize("@ss.hasPermi('function:type:edit')")
    @Log(title = "评语类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BCommentType bCommentType)
    {
        return toAjax(bCommentTypeService.updateBCommentType(bCommentType));
    }

    /**
     * 删除评语类型
     */
    @PreAuthorize("@ss.hasPermi('function:type:remove')")
    @Log(title = "评语类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{commentTypeIds}")
    public AjaxResult remove(@PathVariable Long[] commentTypeIds)
    {
        return toAjax(bCommentTypeService.deleteBCommentTypeByCommentTypeIds(commentTypeIds));
    }
}

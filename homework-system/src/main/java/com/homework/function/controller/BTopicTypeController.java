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
import com.homework.function.domain.BTopicType;
import com.homework.function.service.IBTopicTypeService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 题目类型Controller
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@RestController
@RequestMapping("/function/topictype")
public class BTopicTypeController extends BaseController
{
    @Autowired
    private IBTopicTypeService bTopicTypeService;

    /**
     * 查询题目类型列表
     */
    @PreAuthorize("@ss.hasPermi('function:topictype:list')")
    @GetMapping("/list")
    public TableDataInfo list(BTopicType bTopicType)
    {
        startPage();
        List<BTopicType> list = bTopicTypeService.selectBTopicTypeList(bTopicType);
        return getDataTable(list);
    }

    /**
     * 导出题目类型列表
     */
    @PreAuthorize("@ss.hasPermi('function:topictype:export')")
    @Log(title = "题目类型", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BTopicType bTopicType)
    {
        List<BTopicType> list = bTopicTypeService.selectBTopicTypeList(bTopicType);
        ExcelUtil<BTopicType> util = new ExcelUtil<BTopicType>(BTopicType.class);
        util.exportExcel(response, list, "题目类型数据");
    }

    /**
     * 获取题目类型详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:topictype:query')")
    @GetMapping(value = "/{topicTypeId}")
    public AjaxResult getInfo(@PathVariable("topicTypeId") Long topicTypeId)
    {
        return success(bTopicTypeService.selectBTopicTypeByTopicTypeId(topicTypeId));
    }

    /**
     * 新增题目类型
     */
    @PreAuthorize("@ss.hasPermi('function:topictype:add')")
    @Log(title = "题目类型", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BTopicType bTopicType)
    {
        return toAjax(bTopicTypeService.insertBTopicType(bTopicType));
    }

    /**
     * 修改题目类型
     */
    @PreAuthorize("@ss.hasPermi('function:topictype:edit')")
    @Log(title = "题目类型", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BTopicType bTopicType)
    {
        return toAjax(bTopicTypeService.updateBTopicType(bTopicType));
    }

    /**
     * 删除题目类型
     */
    @PreAuthorize("@ss.hasPermi('function:topictype:remove')")
    @Log(title = "题目类型", businessType = BusinessType.DELETE)
	@DeleteMapping("/{topicTypeIds}")
    public AjaxResult remove(@PathVariable Long[] topicTypeIds)
    {
        return toAjax(bTopicTypeService.deleteBTopicTypeByTopicTypeIds(topicTypeIds));
    }
}

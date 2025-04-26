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
import com.homework.function.domain.BTopicLabel;
import com.homework.function.service.IBTopicLabelService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 标签Controller
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@RestController
@RequestMapping("/function/topiclabel")
public class BTopicLabelController extends BaseController
{
    @Autowired
    private IBTopicLabelService bTopicLabelService;

    /**
     * 查询标签列表
     */
    @PreAuthorize("@ss.hasPermi('function:topiclabel:list')")
    @GetMapping("/list")
    public TableDataInfo list(BTopicLabel bTopicLabel)
    {
        startPage();
        List<BTopicLabel> list = bTopicLabelService.selectBTopicLabelList(bTopicLabel);
        return getDataTable(list);
    }

    /**
     * 导出标签列表
     */
    @PreAuthorize("@ss.hasPermi('function:topiclabel:export')")
    @Log(title = "标签", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BTopicLabel bTopicLabel)
    {
        List<BTopicLabel> list = bTopicLabelService.selectBTopicLabelList(bTopicLabel);
        ExcelUtil<BTopicLabel> util = new ExcelUtil<BTopicLabel>(BTopicLabel.class);
        util.exportExcel(response, list, "标签数据");
    }

    /**
     * 获取标签详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:topiclabel:query')")
    @GetMapping(value = "/{topicLabelId}")
    public AjaxResult getInfo(@PathVariable("topicLabelId") Long topicLabelId)
    {
        return success(bTopicLabelService.selectBTopicLabelByTopicLabelId(topicLabelId));
    }

    /**
     * 新增标签
     */
    @PreAuthorize("@ss.hasPermi('function:topiclabel:add')")
    @Log(title = "标签", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BTopicLabel bTopicLabel)
    {
        return toAjax(bTopicLabelService.insertBTopicLabel(bTopicLabel));
    }

    /**
     * 修改标签
     */
    @PreAuthorize("@ss.hasPermi('function:topiclabel:edit')")
    @Log(title = "标签", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BTopicLabel bTopicLabel)
    {
        return toAjax(bTopicLabelService.updateBTopicLabel(bTopicLabel));
    }

    /**
     * 删除标签
     */
    @PreAuthorize("@ss.hasPermi('function:topiclabel:remove')")
    @Log(title = "标签", businessType = BusinessType.DELETE)
	@DeleteMapping("/{topicLabelIds}")
    public AjaxResult remove(@PathVariable Long[] topicLabelIds)
    {
        return toAjax(bTopicLabelService.deleteBTopicLabelByTopicLabelIds(topicLabelIds));
    }
}

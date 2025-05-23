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
import com.homework.function.domain.BTopicComment;
import com.homework.function.service.IBTopicCommentService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 题目评语中间Controller
 * 
 * @author ruoyi
 * @date 2025-05-23
 */
@RestController
@RequestMapping("/function/topicComment")
public class BTopicCommentController extends BaseController
{
    @Autowired
    private IBTopicCommentService bTopicCommentService;

    /**
     * 查询题目评语中间列表
     */
    @PreAuthorize("@ss.hasPermi('function:topicComment:list')")
    @GetMapping("/list")
    public TableDataInfo list(BTopicComment bTopicComment)
    {
        startPage();
        List<BTopicComment> list = bTopicCommentService.selectBTopicCommentList(bTopicComment);
        return getDataTable(list);
    }

    /**
     * 导出题目评语中间列表
     */
    @PreAuthorize("@ss.hasPermi('function:topicComment:export')")
    @Log(title = "题目评语中间", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BTopicComment bTopicComment)
    {
        List<BTopicComment> list = bTopicCommentService.selectBTopicCommentList(bTopicComment);
        ExcelUtil<BTopicComment> util = new ExcelUtil<BTopicComment>(BTopicComment.class);
        util.exportExcel(response, list, "题目评语中间数据");
    }

    /**
     * 获取题目评语中间详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:topicComment:query')")
    @GetMapping(value = "/{topicId}")
    public AjaxResult getInfo(@PathVariable("topicId") Long topicId)
    {
        return success(bTopicCommentService.selectBTopicCommentByTopicId(topicId));
    }

    /**
     * 新增题目评语中间
     */
    @PreAuthorize("@ss.hasPermi('function:topicComment:add')")
    @Log(title = "题目评语中间", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BTopicComment bTopicComment)
    {
        return toAjax(bTopicCommentService.insertBTopicComment(bTopicComment));
    }

    /**
     * 修改题目评语中间
     */
    @PreAuthorize("@ss.hasPermi('function:topicComment:edit')")
    @Log(title = "题目评语中间", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BTopicComment bTopicComment)
    {
        return toAjax(bTopicCommentService.updateBTopicComment(bTopicComment));
    }

    /**
     * 删除题目评语中间
     */
    @PreAuthorize("@ss.hasPermi('function:topicComment:remove')")
    @Log(title = "题目评语中间", businessType = BusinessType.DELETE)
	@DeleteMapping("/{topicIds}")
    public AjaxResult remove(@PathVariable Long[] topicIds)
    {
        return toAjax(bTopicCommentService.deleteBTopicCommentByTopicIds(topicIds));
    }
}

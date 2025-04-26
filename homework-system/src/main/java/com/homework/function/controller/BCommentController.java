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
import com.homework.function.domain.BComment;
import com.homework.function.service.IBCommentService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 评语Controller
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@RestController
@RequestMapping("/function/comment")
public class BCommentController extends BaseController
{
    @Autowired
    private IBCommentService bCommentService;

    /**
     * 查询评语列表
     */
    @PreAuthorize("@ss.hasPermi('function:comment:list')")
    @GetMapping("/list")
    public TableDataInfo list(BComment bComment)
    {
        startPage();
        List<BComment> list = bCommentService.selectBCommentList(bComment);
        return getDataTable(list);
    }

    /**
     * 导出评语列表
     */
    @PreAuthorize("@ss.hasPermi('function:comment:export')")
    @Log(title = "评语", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BComment bComment)
    {
        List<BComment> list = bCommentService.selectBCommentList(bComment);
        ExcelUtil<BComment> util = new ExcelUtil<BComment>(BComment.class);
        util.exportExcel(response, list, "评语数据");
    }

    /**
     * 获取评语详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:comment:query')")
    @GetMapping(value = "/{commentId}")
    public AjaxResult getInfo(@PathVariable("commentId") Long commentId)
    {
        return success(bCommentService.selectBCommentByCommentId(commentId));
    }

    /**
     * 新增评语
     */
    @PreAuthorize("@ss.hasPermi('function:comment:add')")
    @Log(title = "评语", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BComment bComment)
    {
        return toAjax(bCommentService.insertBComment(bComment));
    }

    /**
     * 修改评语
     */
    @PreAuthorize("@ss.hasPermi('function:comment:edit')")
    @Log(title = "评语", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BComment bComment)
    {
        return toAjax(bCommentService.updateBComment(bComment));
    }

    /**
     * 删除评语
     */
    @PreAuthorize("@ss.hasPermi('function:comment:remove')")
    @Log(title = "评语", businessType = BusinessType.DELETE)
	@DeleteMapping("/{commentIds}")
    public AjaxResult remove(@PathVariable Long[] commentIds)
    {
        return toAjax(bCommentService.deleteBCommentByCommentIds(commentIds));
    }
}

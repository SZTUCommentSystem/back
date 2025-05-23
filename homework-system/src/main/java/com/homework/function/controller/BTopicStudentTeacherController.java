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
import com.homework.function.domain.BTopicStudentTeacher;
import com.homework.function.service.IBTopicStudentTeacherService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 作业题目批改标语Controller
 * 
 * @author ruoyi
 * @date 2025-05-23
 */
@RestController
@RequestMapping("/function/topicStudentTeacher")
public class BTopicStudentTeacherController extends BaseController
{
    @Autowired
    private IBTopicStudentTeacherService bTopicStudentTeacherService;

    /**
     * 查询作业题目批改标语列表
     */
    @PreAuthorize("@ss.hasPermi('function:topicStudentTeacher:list')")
    @GetMapping("/list")
    public TableDataInfo list(BTopicStudentTeacher bTopicStudentTeacher)
    {
        startPage();
        List<BTopicStudentTeacher> list = bTopicStudentTeacherService.selectBTopicStudentTeacherList(bTopicStudentTeacher);
        return getDataTable(list);
    }

    /**
     * 导出作业题目批改标语列表
     */
    @PreAuthorize("@ss.hasPermi('function:topicStudentTeacher:export')")
    @Log(title = "作业题目批改标语", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BTopicStudentTeacher bTopicStudentTeacher)
    {
        List<BTopicStudentTeacher> list = bTopicStudentTeacherService.selectBTopicStudentTeacherList(bTopicStudentTeacher);
        ExcelUtil<BTopicStudentTeacher> util = new ExcelUtil<BTopicStudentTeacher>(BTopicStudentTeacher.class);
        util.exportExcel(response, list, "作业题目批改标语数据");
    }

    /**
     * 获取作业题目批改标语详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:topicStudentTeacher:query')")
    @GetMapping(value = "/{topicStudentId}")
    public AjaxResult getInfo(@PathVariable("topicStudentId") Long topicStudentId)
    {
        return success(bTopicStudentTeacherService.selectBTopicStudentTeacherByTopicStudentId(topicStudentId));
    }

    /**
     * 新增作业题目批改标语
     */
    @PreAuthorize("@ss.hasPermi('function:topicStudentTeacher:add')")
    @Log(title = "作业题目批改标语", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BTopicStudentTeacher bTopicStudentTeacher)
    {
        return toAjax(bTopicStudentTeacherService.insertBTopicStudentTeacher(bTopicStudentTeacher));
    }

    /**
     * 修改作业题目批改标语
     */
    @PreAuthorize("@ss.hasPermi('function:topicStudentTeacher:edit')")
    @Log(title = "作业题目批改标语", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BTopicStudentTeacher bTopicStudentTeacher)
    {
        return toAjax(bTopicStudentTeacherService.updateBTopicStudentTeacher(bTopicStudentTeacher));
    }

    /**
     * 删除作业题目批改标语
     */
    @PreAuthorize("@ss.hasPermi('function:topicStudentTeacher:remove')")
    @Log(title = "作业题目批改标语", businessType = BusinessType.DELETE)
	@DeleteMapping("/{topicStudentIds}")
    public AjaxResult remove(@PathVariable Long[] topicStudentIds)
    {
        return toAjax(bTopicStudentTeacherService.deleteBTopicStudentTeacherByTopicStudentIds(topicStudentIds));
    }
}

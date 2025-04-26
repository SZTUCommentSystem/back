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
import com.homework.function.domain.BTopicStudent;
import com.homework.function.service.IBTopicStudentService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 学生作业题目Controller
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@RestController
@RequestMapping("/function/topicstudent")
public class BTopicStudentController extends BaseController
{
    @Autowired
    private IBTopicStudentService bTopicStudentService;

    /**
     * 查询学生作业题目列表
     */
    @PreAuthorize("@ss.hasPermi('function:topicstudent:list')")
    @GetMapping("/list")
    public TableDataInfo list(BTopicStudent bTopicStudent)
    {
        startPage();
        List<BTopicStudent> list = bTopicStudentService.selectBTopicStudentList(bTopicStudent);
        return getDataTable(list);
    }

    /**
     * 导出学生作业题目列表
     */
    @PreAuthorize("@ss.hasPermi('function:topicstudent:export')")
    @Log(title = "学生作业题目", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BTopicStudent bTopicStudent)
    {
        List<BTopicStudent> list = bTopicStudentService.selectBTopicStudentList(bTopicStudent);
        ExcelUtil<BTopicStudent> util = new ExcelUtil<BTopicStudent>(BTopicStudent.class);
        util.exportExcel(response, list, "学生作业题目数据");
    }

    /**
     * 获取学生作业题目详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:topicstudent:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(bTopicStudentService.selectBTopicStudentById(id));
    }

    /**
     * 新增学生作业题目
     */
    @PreAuthorize("@ss.hasPermi('function:topicstudent:add')")
    @Log(title = "学生作业题目", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BTopicStudent bTopicStudent)
    {
        return toAjax(bTopicStudentService.insertBTopicStudent(bTopicStudent));
    }

    /**
     * 修改学生作业题目
     */
    @PreAuthorize("@ss.hasPermi('function:topicstudent:edit')")
    @Log(title = "学生作业题目", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BTopicStudent bTopicStudent)
    {
        return toAjax(bTopicStudentService.updateBTopicStudent(bTopicStudent));
    }

    /**
     * 删除学生作业题目
     */
    @PreAuthorize("@ss.hasPermi('function:topicstudent:remove')")
    @Log(title = "学生作业题目", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bTopicStudentService.deleteBTopicStudentByIds(ids));
    }
}

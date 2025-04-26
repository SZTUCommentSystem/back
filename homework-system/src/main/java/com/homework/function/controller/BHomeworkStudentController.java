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
import com.homework.function.domain.BHomeworkStudent;
import com.homework.function.service.IBHomeworkStudentService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 学生作业Controller
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@RestController
@RequestMapping("/function/homeworkstudent")
public class BHomeworkStudentController extends BaseController
{
    @Autowired
    private IBHomeworkStudentService bHomeworkStudentService;

    /**
     * 查询学生作业列表
     */
    @PreAuthorize("@ss.hasPermi('function:homeworkstudent:list')")
    @GetMapping("/list")
    public TableDataInfo list(BHomeworkStudent bHomeworkStudent)
    {
        startPage();
        List<BHomeworkStudent> list = bHomeworkStudentService.selectBHomeworkStudentList(bHomeworkStudent);
        return getDataTable(list);
    }

    /**
     * 导出学生作业列表
     */
    @PreAuthorize("@ss.hasPermi('function:homeworkstudent:export')")
    @Log(title = "学生作业", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BHomeworkStudent bHomeworkStudent)
    {
        List<BHomeworkStudent> list = bHomeworkStudentService.selectBHomeworkStudentList(bHomeworkStudent);
        ExcelUtil<BHomeworkStudent> util = new ExcelUtil<BHomeworkStudent>(BHomeworkStudent.class);
        util.exportExcel(response, list, "学生作业数据");
    }

    /**
     * 获取学生作业详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:homeworkstudent:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(bHomeworkStudentService.selectBHomeworkStudentById(id));
    }

    /**
     * 新增学生作业
     */
    @PreAuthorize("@ss.hasPermi('function:homeworkstudent:add')")
    @Log(title = "学生作业", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BHomeworkStudent bHomeworkStudent)
    {
        return toAjax(bHomeworkStudentService.insertBHomeworkStudent(bHomeworkStudent));
    }

    /**
     * 修改学生作业
     */
    @PreAuthorize("@ss.hasPermi('function:homeworkstudent:edit')")
    @Log(title = "学生作业", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BHomeworkStudent bHomeworkStudent)
    {
        return toAjax(bHomeworkStudentService.updateBHomeworkStudent(bHomeworkStudent));
    }

    /**
     * 删除学生作业
     */
    @PreAuthorize("@ss.hasPermi('function:homeworkstudent:remove')")
    @Log(title = "学生作业", businessType = BusinessType.DELETE)
	@DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bHomeworkStudentService.deleteBHomeworkStudentByIds(ids));
    }
}

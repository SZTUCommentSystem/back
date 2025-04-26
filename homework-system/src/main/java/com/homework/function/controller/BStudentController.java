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
import com.homework.function.domain.BStudent;
import com.homework.function.service.IBStudentService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 学生信息Controller
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@RestController
@RequestMapping("/function/student")
public class BStudentController extends BaseController
{
    @Autowired
    private IBStudentService bStudentService;

    /**
     * 查询学生信息列表
     */
    @PreAuthorize("@ss.hasPermi('function:student:list')")
    @GetMapping("/list")
    public TableDataInfo list(BStudent bStudent)
    {
        startPage();
        List<BStudent> list = bStudentService.selectBStudentList(bStudent);
        return getDataTable(list);
    }

    /**
     * 导出学生信息列表
     */
    @PreAuthorize("@ss.hasPermi('function:student:export')")
    @Log(title = "学生信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BStudent bStudent)
    {
        List<BStudent> list = bStudentService.selectBStudentList(bStudent);
        ExcelUtil<BStudent> util = new ExcelUtil<BStudent>(BStudent.class);
        util.exportExcel(response, list, "学生信息数据");
    }

    /**
     * 获取学生信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:student:query')")
    @GetMapping(value = "/{studentId}")
    public AjaxResult getInfo(@PathVariable("studentId") Long studentId)
    {
        return success(bStudentService.selectBStudentByStudentId(studentId));
    }

    /**
     * 新增学生信息
     */
    @PreAuthorize("@ss.hasPermi('function:student:add')")
    @Log(title = "学生信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BStudent bStudent)
    {
        return toAjax(bStudentService.insertBStudent(bStudent));
    }

    /**
     * 修改学生信息
     */
    @PreAuthorize("@ss.hasPermi('function:student:edit')")
    @Log(title = "学生信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BStudent bStudent)
    {
        return toAjax(bStudentService.updateBStudent(bStudent));
    }

    /**
     * 删除学生信息
     */
    @PreAuthorize("@ss.hasPermi('function:student:remove')")
    @Log(title = "学生信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{studentIds}")
    public AjaxResult remove(@PathVariable Long[] studentIds)
    {
        return toAjax(bStudentService.deleteBStudentByStudentIds(studentIds));
    }
}

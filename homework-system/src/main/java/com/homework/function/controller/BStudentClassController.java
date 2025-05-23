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
import com.homework.function.domain.BStudentClass;
import com.homework.function.service.IBStudentClassService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 学生班级信息Controller
 * 
 * @author ruoyi
 * @date 2025-05-23
 */
@RestController
@RequestMapping("/function/studentClass")
public class BStudentClassController extends BaseController
{
    @Autowired
    private IBStudentClassService bStudentClassService;

    /**
     * 查询学生班级信息列表
     */
    @PreAuthorize("@ss.hasPermi('function:studentClass:list')")
    @GetMapping("/list")
    public TableDataInfo list(BStudentClass bStudentClass)
    {
        startPage();
        List<BStudentClass> list = bStudentClassService.selectBStudentClassList(bStudentClass);
        return getDataTable(list);
    }

    /**
     * 导出学生班级信息列表
     */
    @PreAuthorize("@ss.hasPermi('function:studentClass:export')")
    @Log(title = "学生班级信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BStudentClass bStudentClass)
    {
        List<BStudentClass> list = bStudentClassService.selectBStudentClassList(bStudentClass);
        ExcelUtil<BStudentClass> util = new ExcelUtil<BStudentClass>(BStudentClass.class);
        util.exportExcel(response, list, "学生班级信息数据");
    }

    /**
     * 获取学生班级信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:studentClass:query')")
    @GetMapping(value = "/{studentId}")
    public AjaxResult getInfo(@PathVariable("studentId") Long studentId)
    {
        return success(bStudentClassService.selectBStudentClassByStudentId(studentId));
    }

    /**
     * 新增学生班级信息
     */
    @PreAuthorize("@ss.hasPermi('function:studentClass:add')")
    @Log(title = "学生班级信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BStudentClass bStudentClass)
    {
        return toAjax(bStudentClassService.insertBStudentClass(bStudentClass));
    }

    /**
     * 修改学生班级信息
     */
    @PreAuthorize("@ss.hasPermi('function:studentClass:edit')")
    @Log(title = "学生班级信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BStudentClass bStudentClass)
    {
        return toAjax(bStudentClassService.updateBStudentClass(bStudentClass));
    }

    /**
     * 删除学生班级信息
     */
    @PreAuthorize("@ss.hasPermi('function:studentClass:remove')")
    @Log(title = "学生班级信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{studentIds}")
    public AjaxResult remove(@PathVariable Long[] studentIds)
    {
        return toAjax(bStudentClassService.deleteBStudentClassByStudentIds(studentIds));
    }
}

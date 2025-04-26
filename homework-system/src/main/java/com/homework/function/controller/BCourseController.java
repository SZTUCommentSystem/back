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
import com.homework.function.domain.BCourse;
import com.homework.function.service.IBCourseService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 课程Controller
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@RestController
@RequestMapping("/function/course")
public class BCourseController extends BaseController
{
    @Autowired
    private IBCourseService bCourseService;

    /**
     * 查询课程列表
     */
    @PreAuthorize("@ss.hasPermi('function:course:list')")
    @GetMapping("/list")
    public TableDataInfo list(BCourse bCourse)
    {
        startPage();
        List<BCourse> list = bCourseService.selectBCourseList(bCourse);
        return getDataTable(list);
    }

    /**
     * 导出课程列表
     */
    @PreAuthorize("@ss.hasPermi('function:course:export')")
    @Log(title = "课程", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BCourse bCourse)
    {
        List<BCourse> list = bCourseService.selectBCourseList(bCourse);
        ExcelUtil<BCourse> util = new ExcelUtil<BCourse>(BCourse.class);
        util.exportExcel(response, list, "课程数据");
    }

    /**
     * 获取课程详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:course:query')")
    @GetMapping(value = "/{courseId}")
    public AjaxResult getInfo(@PathVariable("courseId") Long courseId)
    {
        return success(bCourseService.selectBCourseByCourseId(courseId));
    }

    /**
     * 新增课程
     */
    @PreAuthorize("@ss.hasPermi('function:course:add')")
    @Log(title = "课程", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BCourse bCourse)
    {
        return toAjax(bCourseService.insertBCourse(bCourse));
    }

    /**
     * 修改课程
     */
    @PreAuthorize("@ss.hasPermi('function:course:edit')")
    @Log(title = "课程", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BCourse bCourse)
    {
        return toAjax(bCourseService.updateBCourse(bCourse));
    }

    /**
     * 删除课程
     */
    @PreAuthorize("@ss.hasPermi('function:course:remove')")
    @Log(title = "课程", businessType = BusinessType.DELETE)
	@DeleteMapping("/{courseIds}")
    public AjaxResult remove(@PathVariable Long[] courseIds)
    {
        return toAjax(bCourseService.deleteBCourseByCourseIds(courseIds));
    }
}

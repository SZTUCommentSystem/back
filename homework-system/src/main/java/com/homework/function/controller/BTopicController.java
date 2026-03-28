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
import com.homework.function.domain.BTopic;
import com.homework.function.service.IBTopicService;
import com.homework.common.utils.poi.ExcelUtil;
import com.homework.common.core.page.TableDataInfo;

/**
 * 题库信息Controller
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@RestController
@RequestMapping("/function/topic")
public class BTopicController extends BaseController
{
    @Autowired
    private IBTopicService bTopicService;

    /**
     * 查询题库信息列表
     */
    @PreAuthorize("@ss.hasPermi('function:topic:list')")
    @GetMapping("/list")
    public TableDataInfo list(BTopic bTopic)
    {
        startPage();
        List<BTopic> list = bTopicService.selectBTopicList(bTopic);
        return getDataTable(list);
    }

    /**
     * 导出题库信息列表
     */
    @PreAuthorize("@ss.hasPermi('function:topic:export')")
    @Log(title = "题库信息", businessType = BusinessType.EXPORT)
    @PostMapping("/export")
    public void export(HttpServletResponse response, BTopic bTopic)
    {
        List<BTopic> list = bTopicService.selectBTopicList(bTopic);
        ExcelUtil<BTopic> util = new ExcelUtil<BTopic>(BTopic.class);
        util.exportExcel(response, list, "题库信息数据");
    }

    /**
     * 获取题库信息详细信息
     */
    @PreAuthorize("@ss.hasPermi('function:topic:query')")
    @GetMapping(value = "/{topicId}")
    public AjaxResult getInfo(@PathVariable("topicId") Long topicId)
    {
        return success(bTopicService.selectBTopicByTopicId(topicId));
    }

    /**
     * 新增题库信息
     */
    @PreAuthorize("@ss.hasPermi('function:topic:add')")
    @Log(title = "题库信息", businessType = BusinessType.INSERT)
    @PostMapping
    public AjaxResult add(@RequestBody BTopic bTopic)
    {
        bTopicService.insertBTopic(bTopic);
        return success();
    }

    /**
     * 修改题库信息
     */
    @PreAuthorize("@ss.hasPermi('function:topic:edit')")
    @Log(title = "题库信息", businessType = BusinessType.UPDATE)
    @PutMapping
    public AjaxResult edit(@RequestBody BTopic bTopic)
    {
        return toAjax(bTopicService.updateBTopic(bTopic));
    }

    /**
     * 删除题库信息
     */
    @PreAuthorize("@ss.hasPermi('function:topic:remove')")
    @Log(title = "题库信息", businessType = BusinessType.DELETE)
	@DeleteMapping("/{topicIds}")
    public AjaxResult remove(@PathVariable Long[] topicIds)
    {
        return toAjax(bTopicService.deleteBTopicByTopicIds(topicIds));
    }
}

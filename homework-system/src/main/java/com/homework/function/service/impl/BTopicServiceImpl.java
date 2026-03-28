package com.homework.function.service.impl;

import java.util.List;

import com.homework.common.utils.StringUtils;
import com.homework.function.domain.BTopicComment;
import com.homework.function.mapper.BTopicCommentMapper;
import net.sf.jsqlparser.expression.LongValue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.homework.function.mapper.BTopicMapper;
import com.homework.function.domain.BTopic;
import com.homework.function.service.IBTopicService;
import org.springframework.transaction.annotation.Transactional;

/**
 * 题库信息Service业务层处理
 * 
 * @author ruoyi
 * @date 2025-04-26
 */
@Service
public class BTopicServiceImpl implements IBTopicService 
{
    @Autowired
    private BTopicMapper bTopicMapper;

    /**
     * 查询题库信息
     * 
     * @param topicId 题库信息主键
     * @return 题库信息
     */
    @Override
    public BTopic selectBTopicByTopicId(Long topicId)
    {
        return bTopicMapper.selectBTopicByTopicId(topicId);
    }

    /**
     * 查询题库信息列表
     * 
     * @param bTopic 题库信息
     * @return 题库信息
     */
    @Override
    public List<BTopic> selectBTopicList(BTopic bTopic)
    {
        return bTopicMapper.selectBTopicList(bTopic);
    }




    @Autowired
    private BTopicCommentMapper bTopicCommentMapper;

    /**
     * 新增题库信息
     * 
     * @param bTopic 题库信息
     * @return 结果
     */
    @Transactional
    @Override
    public void insertBTopic(BTopic bTopic)
    {
        bTopicMapper.insertBTopic(bTopic);
        //删除中间表
        bTopicCommentMapper.deleteBTopicCommentByTopicId(bTopic.getTopicId());
        List<BTopicComment> topicComments = bTopic.getTopicComments();

        String format = String.format("%.2f",  1.0 /topicComments.size());
        for (BTopicComment topicComment : topicComments){
            topicComment.setTopicId(bTopic.getTopicId());
            if(StringUtils.isNotEmpty(bTopic.getIsSvg()) && bTopic.getIsSvg().equals("是")){
                topicComment.setWeightNum(format);
            }
            bTopicCommentMapper.insertBTopicComment(topicComment);
        }
        //添加中间表
//        if(StringUtils.isNotEmpty(bTopic.getCommentIds())){
//            String[] split = bTopic.getCommentIds().split(",");
//            String format = String.format("%.2f",  1.0 /split.length);
//            for (String commentid : split){
//                BTopicComment bTopicComment = new BTopicComment();
//                bTopicComment.setTopicId(bTopic.getTopicId());
//                bTopicComment.setCommentId(Long.parseLong(commentid));
//                bTopicComment.setWeightNum(format);
//                bTopicCommentMapper.insertBTopicComment(bTopicComment);
//            }
//        }
    }

    /**
     * 修改题库信息
     * 
     * @param bTopic 题库信息
     * @return 结果
     */
    @Override
    @Transactional
    public int updateBTopic(BTopic bTopic)
    {
        //删除中间表
        bTopicCommentMapper.deleteBTopicCommentByTopicId(bTopic.getTopicId());
        //添加中间表
        if(StringUtils.isNotEmpty(bTopic.getCommentIds())){
            String[] split = bTopic.getCommentIds().split(",");
            String format = String.format("%.2f",  1.0 /split.length);
            for (String commentid : split){
                BTopicComment bTopicComment = new BTopicComment();
                bTopicComment.setTopicId(bTopic.getTopicId());
                bTopicComment.setCommentId(Long.parseLong(commentid));
                bTopicComment.setWeightNum(format);
                bTopicCommentMapper.insertBTopicComment(bTopicComment);
            }
        }

        return bTopicMapper.updateBTopic(bTopic);
    }

    /**
     * 批量删除题库信息
     * 
     * @param topicIds 需要删除的题库信息主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteBTopicByTopicIds(Long[] topicIds)
    {
        for(Long topicId:topicIds){
            bTopicCommentMapper.deleteBTopicCommentByTopicId(topicId);
        }
        return bTopicMapper.deleteBTopicByTopicIds(topicIds);
    }

    /**
     * 删除题库信息信息
     * 
     * @param topicId 题库信息主键
     * @return 结果
     */
    @Override
    public int deleteBTopicByTopicId(Long topicId)
    {
        bTopicCommentMapper.deleteBTopicCommentByTopicId(topicId);
        return bTopicMapper.deleteBTopicByTopicId(topicId);
    }
}

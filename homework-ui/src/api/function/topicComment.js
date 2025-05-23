import request from '@/utils/request'

// 查询题目评语中间列表
export function listTopicComment(query) {
  return request({
    url: '/function/topicComment/list',
    method: 'get',
    params: query
  })
}

// 查询题目评语中间详细
export function getTopicComment(topicId) {
  return request({
    url: '/function/topicComment/' + topicId,
    method: 'get'
  })
}

// 新增题目评语中间
export function addTopicComment(data) {
  return request({
    url: '/function/topicComment',
    method: 'post',
    data: data
  })
}

// 修改题目评语中间
export function updateTopicComment(data) {
  return request({
    url: '/function/topicComment',
    method: 'put',
    data: data
  })
}

// 删除题目评语中间
export function delTopicComment(topicId) {
  return request({
    url: '/function/topicComment/' + topicId,
    method: 'delete'
  })
}

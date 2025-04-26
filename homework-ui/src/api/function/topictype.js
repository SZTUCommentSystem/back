import request from '@/utils/request'

// 查询题目类型列表
export function listTopictype(query) {
  return request({
    url: '/function/topictype/list',
    method: 'get',
    params: query
  })
}

// 查询题目类型详细
export function getTopictype(topicTypeId) {
  return request({
    url: '/function/topictype/' + topicTypeId,
    method: 'get'
  })
}

// 新增题目类型
export function addTopictype(data) {
  return request({
    url: '/function/topictype',
    method: 'post',
    data: data
  })
}

// 修改题目类型
export function updateTopictype(data) {
  return request({
    url: '/function/topictype',
    method: 'put',
    data: data
  })
}

// 删除题目类型
export function delTopictype(topicTypeId) {
  return request({
    url: '/function/topictype/' + topicTypeId,
    method: 'delete'
  })
}

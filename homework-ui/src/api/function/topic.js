import request from '@/utils/request'

// 查询题库信息列表
export function listTopic(query) {
  return request({
    url: '/function/topic/list',
    method: 'get',
    params: query
  })
}

// 查询题库信息详细
export function getTopic(topicId) {
  return request({
    url: '/function/topic/' + topicId,
    method: 'get'
  })
}

// 新增题库信息
export function addTopic(data) {
  return request({
    url: '/function/topic',
    method: 'post',
    data: data
  })
}

// 修改题库信息
export function updateTopic(data) {
  return request({
    url: '/function/topic',
    method: 'put',
    data: data
  })
}

// 删除题库信息
export function delTopic(topicId) {
  return request({
    url: '/function/topic/' + topicId,
    method: 'delete'
  })
}

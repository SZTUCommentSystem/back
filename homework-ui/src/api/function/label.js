import request from '@/utils/request'

// 查询标签列表
export function listLabel(query) {
  return request({
    url: '/function/label/list',
    method: 'get',
    params: query
  })
}

// 查询标签详细
export function getLabel(topicLabelId) {
  return request({
    url: '/function/label/' + topicLabelId,
    method: 'get'
  })
}

// 新增标签
export function addLabel(data) {
  return request({
    url: '/function/label',
    method: 'post',
    data: data
  })
}

// 修改标签
export function updateLabel(data) {
  return request({
    url: '/function/label',
    method: 'put',
    data: data
  })
}

// 删除标签
export function delLabel(topicLabelId) {
  return request({
    url: '/function/label/' + topicLabelId,
    method: 'delete'
  })
}

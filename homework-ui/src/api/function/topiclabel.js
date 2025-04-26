import request from '@/utils/request'

// 查询标签列表
export function listTopiclabel(query) {
  return request({
    url: '/function/topiclabel/list',
    method: 'get',
    params: query
  })
}

// 查询标签详细
export function getTopiclabel(topicLabelId) {
  return request({
    url: '/function/topiclabel/' + topicLabelId,
    method: 'get'
  })
}

// 新增标签
export function addTopiclabel(data) {
  return request({
    url: '/function/topiclabel',
    method: 'post',
    data: data
  })
}

// 修改标签
export function updateTopiclabel(data) {
  return request({
    url: '/function/topiclabel',
    method: 'put',
    data: data
  })
}

// 删除标签
export function delTopiclabel(topicLabelId) {
  return request({
    url: '/function/topiclabel/' + topicLabelId,
    method: 'delete'
  })
}

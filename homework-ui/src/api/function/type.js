import request from '@/utils/request'

// 查询评语类型列表
export function listType(query) {
  return request({
    url: '/function/type/list',
    method: 'get',
    params: query
  })
}

// 查询评语类型详细
export function getType(commentTypeId) {
  return request({
    url: '/function/type/' + commentTypeId,
    method: 'get'
  })
}

// 新增评语类型
export function addType(data) {
  return request({
    url: '/function/type',
    method: 'post',
    data: data
  })
}

// 修改评语类型
export function updateType(data) {
  return request({
    url: '/function/type',
    method: 'put',
    data: data
  })
}

// 删除评语类型
export function delType(commentTypeId) {
  return request({
    url: '/function/type/' + commentTypeId,
    method: 'delete'
  })
}

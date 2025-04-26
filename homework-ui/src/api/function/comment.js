import request from '@/utils/request'

// 查询评语列表
export function listComment(query) {
  return request({
    url: '/function/comment/list',
    method: 'get',
    params: query
  })
}

// 查询评语详细
export function getComment(commentId) {
  return request({
    url: '/function/comment/' + commentId,
    method: 'get'
  })
}

// 新增评语
export function addComment(data) {
  return request({
    url: '/function/comment',
    method: 'post',
    data: data
  })
}

// 修改评语
export function updateComment(data) {
  return request({
    url: '/function/comment',
    method: 'put',
    data: data
  })
}

// 删除评语
export function delComment(commentId) {
  return request({
    url: '/function/comment/' + commentId,
    method: 'delete'
  })
}

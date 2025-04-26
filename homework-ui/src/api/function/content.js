import request from '@/utils/request'

// 查询作业分类列表
export function listContent(query) {
  return request({
    url: '/function/content/list',
    method: 'get',
    params: query
  })
}

// 查询作业分类详细
export function getContent(homeworkContentId) {
  return request({
    url: '/function/content/' + homeworkContentId,
    method: 'get'
  })
}

// 新增作业分类
export function addContent(data) {
  return request({
    url: '/function/content',
    method: 'post',
    data: data
  })
}

// 修改作业分类
export function updateContent(data) {
  return request({
    url: '/function/content',
    method: 'put',
    data: data
  })
}

// 删除作业分类
export function delContent(homeworkContentId) {
  return request({
    url: '/function/content/' + homeworkContentId,
    method: 'delete'
  })
}

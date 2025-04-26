import request from '@/utils/request'

// 查询作业分类列表
export function listHomeworkcontent(query) {
  return request({
    url: '/function/homeworkcontent/list',
    method: 'get',
    params: query
  })
}

// 查询作业分类详细
export function getHomeworkcontent(homeworkContentId) {
  return request({
    url: '/function/homeworkcontent/' + homeworkContentId,
    method: 'get'
  })
}

// 新增作业分类
export function addHomeworkcontent(data) {
  return request({
    url: '/function/homeworkcontent',
    method: 'post',
    data: data
  })
}

// 修改作业分类
export function updateHomeworkcontent(data) {
  return request({
    url: '/function/homeworkcontent',
    method: 'put',
    data: data
  })
}

// 删除作业分类
export function delHomeworkcontent(homeworkContentId) {
  return request({
    url: '/function/homeworkcontent/' + homeworkContentId,
    method: 'delete'
  })
}

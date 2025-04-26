import request from '@/utils/request'

// 查询作业信息列表
export function listHomework(query) {
  return request({
    url: '/function/homework/list',
    method: 'get',
    params: query
  })
}

// 查询作业信息详细
export function getHomework(homeworkId) {
  return request({
    url: '/function/homework/' + homeworkId,
    method: 'get'
  })
}

// 新增作业信息
export function addHomework(data) {
  return request({
    url: '/function/homework',
    method: 'post',
    data: data
  })
}

// 修改作业信息
export function updateHomework(data) {
  return request({
    url: '/function/homework',
    method: 'put',
    data: data
  })
}

// 删除作业信息
export function delHomework(homeworkId) {
  return request({
    url: '/function/homework/' + homeworkId,
    method: 'delete'
  })
}

import request from '@/utils/request'

// 查询学生作业列表
export function listHomeworkstudent(query) {
  return request({
    url: '/function/homeworkstudent/list',
    method: 'get',
    params: query
  })
}

// 查询学生作业详细
export function getHomeworkstudent(id) {
  return request({
    url: '/function/homeworkstudent/' + id,
    method: 'get'
  })
}

// 新增学生作业
export function addHomeworkstudent(data) {
  return request({
    url: '/function/homeworkstudent',
    method: 'post',
    data: data
  })
}

// 修改学生作业
export function updateHomeworkstudent(data) {
  return request({
    url: '/function/homeworkstudent',
    method: 'put',
    data: data
  })
}

// 删除学生作业
export function delHomeworkstudent(id) {
  return request({
    url: '/function/homeworkstudent/' + id,
    method: 'delete'
  })
}

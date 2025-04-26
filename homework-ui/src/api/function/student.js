import request from '@/utils/request'

// 查询学生作业列表
export function listStudent(query) {
  return request({
    url: '/function/student/list',
    method: 'get',
    params: query
  })
}

// 查询学生作业详细
export function getStudent(id) {
  return request({
    url: '/function/student/' + id,
    method: 'get'
  })
}

// 新增学生作业
export function addStudent(data) {
  return request({
    url: '/function/student',
    method: 'post',
    data: data
  })
}

// 修改学生作业
export function updateStudent(data) {
  return request({
    url: '/function/student',
    method: 'put',
    data: data
  })
}

// 删除学生作业
export function delStudent(id) {
  return request({
    url: '/function/student/' + id,
    method: 'delete'
  })
}

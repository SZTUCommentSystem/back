import request from '@/utils/request'

// 查询学生班级信息列表
export function listStudentClass(query) {
  return request({
    url: '/function/studentClass/list',
    method: 'get',
    params: query
  })
}

// 查询学生班级信息详细
export function getStudentClass(studentId) {
  return request({
    url: '/function/studentClass/' + studentId,
    method: 'get'
  })
}

// 新增学生班级信息
export function addStudentClass(data) {
  return request({
    url: '/function/studentClass',
    method: 'post',
    data: data
  })
}

// 修改学生班级信息
export function updateStudentClass(data) {
  return request({
    url: '/function/studentClass',
    method: 'put',
    data: data
  })
}

// 删除学生班级信息
export function delStudentClass(studentId) {
  return request({
    url: '/function/studentClass/' + studentId,
    method: 'delete'
  })
}

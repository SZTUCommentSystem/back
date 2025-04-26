import request from '@/utils/request'

// 查询班级信息列表
export function listBclass(query) {
  return request({
    url: '/function/bclass/list',
    method: 'get',
    params: query
  })
}

// 查询班级信息详细
export function getBclass(classId) {
  return request({
    url: '/function/bclass/' + classId,
    method: 'get'
  })
}

// 新增班级信息
export function addBclass(data) {
  return request({
    url: '/function/bclass',
    method: 'post',
    data: data
  })
}

// 修改班级信息
export function updateBclass(data) {
  return request({
    url: '/function/bclass',
    method: 'put',
    data: data
  })
}

// 删除班级信息
export function delBclass(classId) {
  return request({
    url: '/function/bclass/' + classId,
    method: 'delete'
  })
}

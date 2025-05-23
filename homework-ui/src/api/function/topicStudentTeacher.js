import request from '@/utils/request'

// 查询作业题目批改标语列表
export function listTopicStudentTeacher(query) {
  return request({
    url: '/function/topicStudentTeacher/list',
    method: 'get',
    params: query
  })
}

// 查询作业题目批改标语详细
export function getTopicStudentTeacher(topicStudentId) {
  return request({
    url: '/function/topicStudentTeacher/' + topicStudentId,
    method: 'get'
  })
}

// 新增作业题目批改标语
export function addTopicStudentTeacher(data) {
  return request({
    url: '/function/topicStudentTeacher',
    method: 'post',
    data: data
  })
}

// 修改作业题目批改标语
export function updateTopicStudentTeacher(data) {
  return request({
    url: '/function/topicStudentTeacher',
    method: 'put',
    data: data
  })
}

// 删除作业题目批改标语
export function delTopicStudentTeacher(topicStudentId) {
  return request({
    url: '/function/topicStudentTeacher/' + topicStudentId,
    method: 'delete'
  })
}

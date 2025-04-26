import request from '@/utils/request'

// 查询学生作业题目列表
export function listTopicstudent(query) {
  return request({
    url: '/function/topicstudent/list',
    method: 'get',
    params: query
  })
}

// 查询学生作业题目详细
export function getTopicstudent(id) {
  return request({
    url: '/function/topicstudent/' + id,
    method: 'get'
  })
}

// 新增学生作业题目
export function addTopicstudent(data) {
  return request({
    url: '/function/topicstudent',
    method: 'post',
    data: data
  })
}

// 修改学生作业题目
export function updateTopicstudent(data) {
  return request({
    url: '/function/topicstudent',
    method: 'put',
    data: data
  })
}

// 删除学生作业题目
export function delTopicstudent(id) {
  return request({
    url: '/function/topicstudent/' + id,
    method: 'delete'
  })
}

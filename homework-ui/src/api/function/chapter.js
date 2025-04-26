import request from '@/utils/request'

// 查询章节信息列表
export function listChapter(query) {
  return request({
    url: '/function/chapter/list',
    method: 'get',
    params: query
  })
}

// 查询章节信息详细
export function getChapter(chapterId) {
  return request({
    url: '/function/chapter/' + chapterId,
    method: 'get'
  })
}

// 新增章节信息
export function addChapter(data) {
  return request({
    url: '/function/chapter',
    method: 'post',
    data: data
  })
}

// 修改章节信息
export function updateChapter(data) {
  return request({
    url: '/function/chapter',
    method: 'put',
    data: data
  })
}

// 删除章节信息
export function delChapter(chapterId) {
  return request({
    url: '/function/chapter/' + chapterId,
    method: 'delete'
  })
}

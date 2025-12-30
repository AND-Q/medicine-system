import request from '@/utils/request';

// 查询药品列表
export function listMedicine(query) {
  return request({
    url: '/medicine/list',
    method: 'get',
    params: query
  });
}

// 查询药品详细
export function getMedicine(medicineId) {
  return request({
    url: '/medicine/' + medicineId,
    method: 'get'
  });
}

// 新增药品
export function addMedicine(data) {
  return request({
    url: '/medicine',
    method: 'post',
    data: data
  });
}

// 修改药品
export function updateMedicine(data) {
  return request({
    url: '/medicine',
    method: 'put',
    data: data
  });
}

// 删除药品
export function delMedicine(medicineId) {
  return request({
    url: '/medicine/' + medicineId,
    method: 'delete'
  });
}

// 导出药品
export function exportMedicine(query) {
  return request({
    url: '/medicine/export',
    method: 'post',
    params: query,
    responseType: 'blob',
    headers: {
      'Accept': 'application/vnd.openxmlformats-officedocument.spreadsheetml.sheet'
    }
  });
}

// 查询即将过期药品
export function listExpiringMedicines(days) {
  return request({
    url: '/medicine/expiring',
    method: 'get',
    params: { days }
  });
} 
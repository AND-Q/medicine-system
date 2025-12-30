<template>
  <div class="app-container">
    <el-card class="box-card">
      <template #header>
        <div class="card-header">
          <span>药品详情</span>
          <div class="right-btns">
            <el-button type="primary" icon="Edit" @click="handleEdit">编辑</el-button>
            <el-button @click="goBack">返回</el-button>
          </div>
        </div>
      </template>
      <el-descriptions :column="2" border>
        <el-descriptions-item label="药品名称">{{ medicine.medicineName }}</el-descriptions-item>
        <el-descriptions-item label="药品分类">
          <el-tag :type="medicine.category === 0 ? 'danger' : 'success'">
            {{ medicine.category === 0 ? '处方药' : '非处方药/OTC' }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="药品规格">{{ medicine.specification }}</el-descriptions-item>
        <el-descriptions-item label="生产厂家">{{ medicine.manufacturer }}</el-descriptions-item>
        <el-descriptions-item label="批准文号">{{ medicine.approvalNumber }}</el-descriptions-item>
        <el-descriptions-item label="药品单价">{{ medicine.price }} 元</el-descriptions-item>
        <el-descriptions-item label="库存数量">
          <el-tag :type="medicine.stock === 0 ? 'danger' : medicine.stock <= 10 ? 'warning' : 'success'">
            {{ medicine.stock }}
          </el-tag>
        </el-descriptions-item>
        <el-descriptions-item label="存储条件">{{ medicine.storageConditions }}</el-descriptions-item>
        <el-descriptions-item label="生产日期">{{ formatDate(medicine.productionDate) }}</el-descriptions-item>
        <el-descriptions-item label="有效期至">{{ formatDate(medicine.expirationDate) }}</el-descriptions-item>
        <el-descriptions-item label="药品成分" :span="2">{{ medicine.ingredients }}</el-descriptions-item>
        <el-descriptions-item label="适应症" :span="2">{{ medicine.indications }}</el-descriptions-item>
        <el-descriptions-item label="用法用量" :span="2">{{ medicine.dosage }}</el-descriptions-item>
        <el-descriptions-item label="不良反应" :span="2">{{ medicine.adverseReactions }}</el-descriptions-item>
        <el-descriptions-item label="禁忌" :span="2">{{ medicine.contraindications }}</el-descriptions-item>
        <el-descriptions-item label="注意事项" :span="2">{{ medicine.precautions }}</el-descriptions-item>
        <el-descriptions-item label="备注" :span="2">{{ medicine.remark }}</el-descriptions-item>
        <el-descriptions-item label="创建时间" :span="2">{{ formatDateTime(medicine.createTime) }}</el-descriptions-item>
      </el-descriptions>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { getMedicine } from '@/api/medicine';

const route = useRoute();
const router = useRouter();
const medicine = ref({});

// 获取药品详情
const getDetail = async (id) => {
  try {
    const res = await getMedicine(id);
    medicine.value = res.data;
  } catch (error) {
    console.error('获取药品详情失败', error);
  }
};

// 格式化日期
const formatDate = (date) => {
  if (!date) return '';
  const d = new Date(date);
  const year = d.getFullYear();
  const month = String(d.getMonth() + 1).padStart(2, '0');
  const day = String(d.getDate()).padStart(2, '0');
  return `${year}-${month}-${day}`;
};

// 格式化日期时间
const formatDateTime = (datetime) => {
  if (!datetime) return '';
  const d = new Date(datetime);
  const year = d.getFullYear();
  const month = String(d.getMonth() + 1).padStart(2, '0');
  const day = String(d.getDate()).padStart(2, '0');
  const hour = String(d.getHours()).padStart(2, '0');
  const minute = String(d.getMinutes()).padStart(2, '0');
  const second = String(d.getSeconds()).padStart(2, '0');
  return `${year}-${month}-${day} ${hour}:${minute}:${second}`;
};

// 编辑
const handleEdit = () => {
  router.push(`/medicine/edit/${medicine.value.medicineId}`);
};

// 返回
const goBack = () => {
  router.push('/medicine');
};

onMounted(() => {
  const id = route.params.id;
  if (id) {
    getDetail(id);
  }
});
</script>

<style scoped>
.app-container {
  padding: 20px;
}

.card-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
}

.right-btns {
  display: flex;
  gap: 10px;
}
</style> 
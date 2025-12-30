<template>
  <div class="app-container">
    <el-card class="box-card">
      <template #header>
        <div class="card-header">
          <span>临期药品预警</span>
          <div class="right-btns">
            <el-select v-model="days" placeholder="预警天数" style="width: 120px;">
              <el-option label="7天" :value="7" />
              <el-option label="15天" :value="15" />
              <el-option label="30天" :value="30" />
              <el-option label="60天" :value="60" />
              <el-option label="90天" :value="90" />
            </el-select>
            <el-button type="primary" icon="Refresh" @click="getList">刷新</el-button>
          </div>
        </div>
      </template>
      <el-table
        v-loading="loading"
        :data="expiringList"
        row-key="medicineId"
        border
        style="width: 100%"
      >
        <el-table-column label="序号" type="index" width="50" align="center" />
        <el-table-column label="药品名称" prop="medicineName" min-width="150" show-overflow-tooltip />
        <el-table-column label="药品分类" prop="category" width="120" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.category === 0 ? 'danger' : 'success'">
              {{ scope.row.category === 0 ? '处方药' : '非处方药/OTC' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="规格" prop="specification" width="120" align="center" show-overflow-tooltip />
        <el-table-column label="生产厂家" prop="manufacturer" min-width="180" show-overflow-tooltip />
        <el-table-column label="库存" prop="stock" width="80" align="center">
          <template #default="scope">
            <el-tag :type="scope.row.stock === 0 ? 'danger' : scope.row.stock <= 10 ? 'warning' : 'success'">
              {{ scope.row.stock }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="有效期至" prop="expirationDate" width="120" align="center">
          <template #default="scope">
            <span>{{ formatDate(scope.row.expirationDate) }}</span>
          </template>
        </el-table-column>
        <el-table-column label="剩余天数" width="100" align="center">
          <template #default="scope">
            <el-tag :type="getRemainingDaysType(scope.row.expirationDate)">
              {{ getRemainingDays(scope.row.expirationDate) }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" align="center">
          <template #default="scope">
            <el-button type="primary" link icon="View" @click="handleDetail(scope.row)">详情</el-button>
            <el-button type="success" link icon="Edit" @click="handleUpdate(scope.row)">编辑</el-button>
          </template>
        </el-table-column>
      </el-table>
      
      <div v-if="expiringList.length === 0" class="empty-block">
        <el-empty description="暂无临期药品" />
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { listExpiringMedicines } from '@/api/medicine';

const router = useRouter();
const loading = ref(false);
const expiringList = ref([]);
const days = ref(30);

// 格式化日期
const formatDate = (date) => {
  if (!date) return '';
  const d = new Date(date);
  const year = d.getFullYear();
  const month = String(d.getMonth() + 1).padStart(2, '0');
  const day = String(d.getDate()).padStart(2, '0');
  return `${year}-${month}-${day}`;
};

// 获取剩余天数
const getRemainingDays = (expirationDate) => {
  if (!expirationDate) return '';
  const today = new Date();
  today.setHours(0, 0, 0, 0);
  const expDate = new Date(expirationDate);
  const diffTime = expDate - today;
  const diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24));
  return diffDays <= 0 ? '已过期' : `${diffDays}天`;
};

// 获取剩余天数标签类型
const getRemainingDaysType = (expirationDate) => {
  if (!expirationDate) return '';
  const today = new Date();
  today.setHours(0, 0, 0, 0);
  const expDate = new Date(expirationDate);
  const diffTime = expDate - today;
  const diffDays = Math.ceil(diffTime / (1000 * 60 * 60 * 24));
  
  if (diffDays <= 0) {
    return 'danger';
  } else if (diffDays <= 7) {
    return 'danger';
  } else if (diffDays <= 30) {
    return 'warning';
  } else {
    return 'info';
  }
};

// 获取临期药品列表
const getList = async () => {
  loading.value = true;
  try {
    const res = await listExpiringMedicines(days.value);
    expiringList.value = res.data;
  } catch (error) {
    console.error('获取临期药品列表失败', error);
  } finally {
    loading.value = false;
  }
};

// 详情
const handleDetail = (row) => {
  router.push(`/medicine/detail/${row.medicineId}`);
};

// 编辑
const handleUpdate = (row) => {
  router.push(`/medicine/edit/${row.medicineId}`);
};

onMounted(() => {
  getList();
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
  align-items: center;
}

.empty-block {
  margin-top: 20px;
  text-align: center;
}
</style> 
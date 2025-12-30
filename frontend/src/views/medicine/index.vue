<template>
  <div class="app-container">
    <el-card class="box-card">
      <template #header>
        <div class="card-header">
          <span>药品信息查询</span>
        </div>
      </template>
      <el-form :model="queryParams" ref="queryForm" :inline="true">
        <el-form-item label="关键词" prop="keyword">
          <el-input
            v-model="queryParams.keyword"
            placeholder="药品名称/成分"
            clearable
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="药品分类" prop="category">
          <el-select v-model="queryParams.category" placeholder="请选择" clearable>
            <el-option label="处方药" :value="0" />
            <el-option label="非处方药/OTC" :value="1" />
          </el-select>
        </el-form-item>
        <el-form-item label="生产厂家" prop="manufacturer">
          <el-input
            v-model="queryParams.manufacturer"
            placeholder="生产厂家"
            clearable
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="库存状态" prop="stockStatus">
          <el-select v-model="queryParams.stockStatus" placeholder="请选择" clearable>
            <el-option label="无库存" :value="0" />
            <el-option label="低库存" :value="1" />
            <el-option label="有库存" :value="2" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card class="box-card" style="margin-top: 20px">
      <template #header>
        <div class="card-header">
          <span>药品列表</span>
          <div class="right-btns">
            <el-button type="success" icon="Download" @click="handleExport">导出Excel</el-button>
            <el-button type="primary" icon="Plus" @click="handleAdd">新增药品</el-button>
          </div>
        </div>
      </template>
      <el-table
        v-loading="loading"
        :data="medicineList"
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
        <el-table-column label="操作" width="200" align="center">
          <template #default="scope">
            <el-button type="primary" link icon="View" @click="handleDetail(scope.row)">详情</el-button>
            <el-button type="success" link icon="Edit" @click="handleUpdate(scope.row)">编辑</el-button>
            <el-button type="danger" link icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>
      
      <pagination
        v-show="total > 0"
        :total="total"
        :page="queryParams.pageNum"
        :limit="queryParams.pageSize"
        @update:page="val => queryParams.pageNum = val"
        @update:limit="val => queryParams.pageSize = val"
        @pagination="getList"
      />
    </el-card>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue';
import { useRouter } from 'vue-router';
import { listMedicine, delMedicine, exportMedicine } from '@/api/medicine';
import { ElMessageBox, ElMessage } from 'element-plus';

// 分页组件
const Pagination = {
  props: {
    total: {
      type: Number,
      required: true
    },
    page: {
      type: Number,
      default: 1
    },
    limit: {
      type: Number,
      default: 10
    }
  },
  emits: ['update:page', 'update:limit', 'pagination'],
  setup(props, { emit }) {
    const handleSizeChange = (val) => {
      emit('update:limit', val);
      emit('pagination', { page: props.page, limit: val });
    };
    const handleCurrentChange = (val) => {
      emit('update:page', val);
      emit('pagination', { page: val, limit: props.limit });
    };
    return {
      handleSizeChange,
      handleCurrentChange
    };
  },
  template: `
    <div class="pagination-container">
      <el-pagination
        background
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        :page-sizes="[10, 20, 30, 50]"
        :page-size="limit"
        :current-page="page"
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
      />
    </div>
  `
};

const router = useRouter();
const loading = ref(false);
const total = ref(0);
const medicineList = ref([]);
const queryParams = ref({
  pageNum: 1,
  pageSize: 10,
  keyword: undefined,
  category: undefined,
  manufacturer: undefined,
  stockStatus: undefined
});

// 格式化日期
const formatDate = (date) => {
  if (!date) return '';
  const d = new Date(date);
  const year = d.getFullYear();
  const month = String(d.getMonth() + 1).padStart(2, '0');
  const day = String(d.getDate()).padStart(2, '0');
  return `${year}-${month}-${day}`;
};

// 获取药品列表
const getList = async () => {
  loading.value = true;
  try {
    const res = await listMedicine(queryParams.value);
    medicineList.value = res.data.records;
    total.value = res.data.total;
  } catch (error) {
    console.error('获取药品列表失败', error);
  } finally {
    loading.value = false;
  }
};

// 查询
const handleQuery = () => {
  queryParams.value.pageNum = 1;
  getList();
};

// 重置
const resetQuery = () => {
  queryParams.value = {
    pageNum: 1,
    pageSize: 10,
    keyword: undefined,
    category: undefined,
    manufacturer: undefined,
    stockStatus: undefined
  };
  handleQuery();
};

// 新增
const handleAdd = () => {
  router.push('/medicine/add');
};

// 详情
const handleDetail = (row) => {
  router.push(`/medicine/detail/${row.medicineId}`);
};

// 编辑
const handleUpdate = (row) => {
  router.push(`/medicine/edit/${row.medicineId}`);
};

// 删除
const handleDelete = (row) => {
  ElMessageBox.confirm(`确认删除药品 ${row.medicineName} 吗?`, '提示', {
    confirmButtonText: '确定',
    cancelButtonText: '取消',
    type: 'warning'
  }).then(() => {
    delMedicine(row.medicineId).then(() => {
      ElMessage.success('删除成功');
      getList();
    });
  }).catch(() => {});
};

// 导出
const handleExport = () => {
  try {
    // 创建表单数据
    const formData = new FormData();
    // 添加查询参数
    Object.keys(queryParams.value).forEach(key => {
      if (queryParams.value[key] !== undefined && queryParams.value[key] !== null) {
        formData.append(key, queryParams.value[key]);
      }
    });
    
    // 使用fetch API替代axios，直接处理二进制流
    fetch('/api/medicine/export', {
      method: 'POST',
      body: formData,
    })
    .then(response => {
      if (!response.ok) {
        return response.json().then(data => {
          throw new Error(data.msg || '导出失败');
        });
      }
      return response.blob();
    })
    .then(blob => {
      const url = window.URL.createObjectURL(blob);
      const link = document.createElement('a');
      link.href = url;
      link.download = '药品数据.xlsx';
      document.body.appendChild(link);
      link.click();
      window.URL.revokeObjectURL(url);
      document.body.removeChild(link);
      ElMessage.success('导出成功');
    })
    .catch(error => {
      console.error('导出Excel失败', error);
      ElMessage.error(error.message || '导出失败，请联系管理员');
    });
  } catch (error) {
    console.error('导出Excel失败', error);
    ElMessage.error('导出失败，请联系管理员');
  }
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
}

.pagination-container {
  margin-top: 20px;
  text-align: right;
}
</style> 
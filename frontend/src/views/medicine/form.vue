<template>
  <div class="app-container">
    <el-card class="box-card">
      <template #header>
        <div class="card-header">
          <span>{{ isEdit ? '编辑药品' : '新增药品' }}</span>
        </div>
      </template>
      <el-form
        ref="formRef"
        :model="form"
        :rules="rules"
        label-width="100px"
      >
        <el-row :gutter="20">
          <el-col :span="12">
            <el-form-item label="药品名称" prop="medicineName">
              <el-input v-model="form.medicineName" placeholder="请输入药品名称" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="药品分类" prop="category">
              <el-select v-model="form.category" placeholder="请选择药品分类">
                <el-option label="处方药" :value="0" />
                <el-option label="非处方药/OTC" :value="1" />
              </el-select>
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="药品规格" prop="specification">
              <el-input v-model="form.specification" placeholder="请输入药品规格" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="生产厂家" prop="manufacturer">
              <el-input v-model="form.manufacturer" placeholder="请输入生产厂家" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="批准文号" prop="approvalNumber">
              <el-input v-model="form.approvalNumber" placeholder="请输入批准文号" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="药品单价" prop="price">
              <el-input-number v-model="form.price" :precision="2" :step="0.1" :min="0" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="库存数量" prop="stock">
              <el-input-number v-model="form.stock" :min="0" :step="1" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="存储条件" prop="storageConditions">
              <el-input v-model="form.storageConditions" placeholder="请输入存储条件" />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="生产日期" prop="productionDate">
              <el-date-picker
                v-model="form.productionDate"
                type="date"
                placeholder="选择生产日期"
                value-format="YYYY-MM-DD"
              />
            </el-form-item>
          </el-col>
          <el-col :span="12">
            <el-form-item label="有效期至" prop="expirationDate">
              <el-date-picker
                v-model="form.expirationDate"
                type="date"
                placeholder="选择有效期"
                value-format="YYYY-MM-DD"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="药品成分" prop="ingredients">
              <el-input
                v-model="form.ingredients"
                type="textarea"
                placeholder="请输入药品成分"
                :rows="2"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="适应症" prop="indications">
              <el-input
                v-model="form.indications"
                type="textarea"
                placeholder="请输入适应症"
                :rows="2"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="用法用量" prop="dosage">
              <el-input
                v-model="form.dosage"
                type="textarea"
                placeholder="请输入用法用量"
                :rows="2"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="不良反应" prop="adverseReactions">
              <el-input
                v-model="form.adverseReactions"
                type="textarea"
                placeholder="请输入不良反应"
                :rows="2"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="禁忌" prop="contraindications">
              <el-input
                v-model="form.contraindications"
                type="textarea"
                placeholder="请输入禁忌"
                :rows="2"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="注意事项" prop="precautions">
              <el-input
                v-model="form.precautions"
                type="textarea"
                placeholder="请输入注意事项"
                :rows="2"
              />
            </el-form-item>
          </el-col>
          <el-col :span="24">
            <el-form-item label="备注" prop="remark">
              <el-input
                v-model="form.remark"
                type="textarea"
                placeholder="请输入备注"
                :rows="2"
              />
            </el-form-item>
          </el-col>
        </el-row>
      </el-form>
      <div class="form-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive, computed, onMounted } from 'vue';
import { useRoute, useRouter } from 'vue-router';
import { ElMessage } from 'element-plus';
import { getMedicine, addMedicine, updateMedicine } from '@/api/medicine';

const route = useRoute();
const router = useRouter();
const formRef = ref(null);

// 是否为编辑模式
const isEdit = computed(() => {
  return route.path.includes('/edit/');
});

// 表单数据
const form = reactive({
  medicineId: undefined,
  medicineName: '',
  category: undefined,
  specification: '',
  manufacturer: '',
  approvalNumber: '',
  ingredients: '',
  indications: '',
  dosage: '',
  adverseReactions: '',
  contraindications: '',
  precautions: '',
  price: 0,
  stock: 0,
  productionDate: '',
  expirationDate: '',
  storageConditions: '',
  remark: ''
});

// 表单校验规则
const rules = reactive({
  medicineName: [
    { required: true, message: '请输入药品名称', trigger: 'blur' }
  ],
  category: [
    { required: true, message: '请选择药品分类', trigger: 'change' }
  ],
  stock: [
    { required: true, message: '请输入库存数量', trigger: 'blur' },
    { type: 'number', min: 0, message: '库存数量不能小于0', trigger: 'blur' }
  ],
  expirationDate: [
    { required: true, message: '请选择有效期', trigger: 'change' },
    {
      validator: (rule, value, callback) => {
        if (form.productionDate && value && new Date(value) <= new Date(form.productionDate)) {
          callback(new Error('有效期必须晚于生产日期'));
        } else {
          callback();
        }
      },
      trigger: 'change'
    }
  ]
});

// 获取药品详情
const getDetail = async (id) => {
  try {
    const res = await getMedicine(id);
    Object.assign(form, res.data);
    // 格式化日期
    if (form.productionDate) {
      form.productionDate = formatDate(form.productionDate);
    }
    if (form.expirationDate) {
      form.expirationDate = formatDate(form.expirationDate);
    }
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

// 提交表单
const submitForm = () => {
  formRef.value.validate(async (valid) => {
    if (valid) {
      try {
        if (isEdit.value) {
          await updateMedicine(form);
          ElMessage.success('修改成功');
        } else {
          await addMedicine(form);
          ElMessage.success('新增成功');
        }
        router.push('/medicine');
      } catch (error) {
        console.error('提交表单失败', error);
      }
    }
  });
};

// 取消
const cancel = () => {
  router.push('/medicine');
};

onMounted(() => {
  if (isEdit.value) {
    const id = route.params.id;
    if (id) {
      getDetail(id);
    }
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

.form-footer {
  margin-top: 20px;
  text-align: center;
}
</style> 
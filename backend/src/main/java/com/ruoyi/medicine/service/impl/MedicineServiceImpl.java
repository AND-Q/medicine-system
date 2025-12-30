package com.ruoyi.medicine.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.ruoyi.medicine.domain.Medicine;
import com.ruoyi.medicine.domain.MedicineQuery;
import com.ruoyi.medicine.mapper.MedicineMapper;
import com.ruoyi.medicine.service.IMedicineService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

/**
 * 药品服务实现类
 */
@Service
public class MedicineServiceImpl extends ServiceImpl<MedicineMapper, Medicine> implements IMedicineService {

    @Autowired
    private MedicineMapper medicineMapper;

    /**
     * 查询药品列表
     *
     * @param query 查询参数
     * @return 药品信息分页数据
     */
    @Override
    public IPage<Medicine> selectMedicineList(MedicineQuery query) {
        Page<Medicine> page = new Page<>(query.getPageNum(), query.getPageSize());
        return medicineMapper.selectMedicineList(page, query);
    }

    /**
     * 根据ID查询药品详细信息
     *
     * @param medicineId 药品ID
     * @return 药品信息
     */
    @Override
    public Medicine selectMedicineById(Long medicineId) {
        return medicineMapper.selectById(medicineId);
    }

    /**
     * 新增药品
     *
     * @param medicine 药品信息
     * @return 结果
     */
    @Override
    public boolean insertMedicine(Medicine medicine) {
        medicine.setCreateTime(new Date());
        return medicineMapper.insert(medicine) > 0;
    }

    /**
     * 修改药品
     *
     * @param medicine 药品信息
     * @return 结果
     */
    @Override
    public boolean updateMedicine(Medicine medicine) {
        medicine.setUpdateTime(new Date());
        return medicineMapper.updateById(medicine) > 0;
    }

    /**
     * 批量删除药品
     *
     * @param medicineIds 需要删除的药品ID数组
     * @return 结果
     */
    @Override
    public boolean deleteMedicineByIds(Long[] medicineIds) {
        return this.removeByIds(Arrays.asList(medicineIds));
    }

    /**
     * 删除药品信息
     *
     * @param medicineId 药品ID
     * @return 结果
     */
    @Override
    public boolean deleteMedicineById(Long medicineId) {
        return medicineMapper.deleteById(medicineId) > 0;
    }

    /**
     * 查询即将过期的药品列表
     *
     * @param days 提前预警天数
     * @return 药品列表
     */
    @Override
    public List<Medicine> selectExpiringMedicines(int days) {
        Calendar calendar = Calendar.getInstance();
        calendar.add(Calendar.DAY_OF_MONTH, days);
        Date expirationDate = calendar.getTime();
        return medicineMapper.selectExpiringMedicines(expirationDate);
    }
} 
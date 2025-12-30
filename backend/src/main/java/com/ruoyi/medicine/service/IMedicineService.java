package com.ruoyi.medicine.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.ruoyi.medicine.domain.Medicine;
import com.ruoyi.medicine.domain.MedicineQuery;

import java.util.List;

/**
 * 药品服务接口
 */
public interface IMedicineService extends IService<Medicine> {
    /**
     * 查询药品列表
     *
     * @param query 查询参数
     * @return 药品信息分页数据
     */
    IPage<Medicine> selectMedicineList(MedicineQuery query);

    /**
     * 根据ID查询药品详细信息
     *
     * @param medicineId 药品ID
     * @return 药品信息
     */
    Medicine selectMedicineById(Long medicineId);

    /**
     * 新增药品
     *
     * @param medicine 药品信息
     * @return 结果
     */
    boolean insertMedicine(Medicine medicine);

    /**
     * 修改药品
     *
     * @param medicine 药品信息
     * @return 结果
     */
    boolean updateMedicine(Medicine medicine);

    /**
     * 批量删除药品
     *
     * @param medicineIds 需要删除的药品ID数组
     * @return 结果
     */
    boolean deleteMedicineByIds(Long[] medicineIds);

    /**
     * 删除药品信息
     *
     * @param medicineId 药品ID
     * @return 结果
     */
    boolean deleteMedicineById(Long medicineId);

    /**
     * 查询即将过期的药品列表
     *
     * @param days 提前预警天数
     * @return 药品列表
     */
    List<Medicine> selectExpiringMedicines(int days);
} 
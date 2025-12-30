package com.ruoyi.medicine.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.ruoyi.medicine.domain.Medicine;
import com.ruoyi.medicine.domain.MedicineQuery;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;

/**
 * 药品Mapper接口
 */
@Repository
public interface MedicineMapper extends BaseMapper<Medicine> {
    /**
     * 查询药品列表
     *
     * @param page  分页参数
     * @param query 查询参数
     * @return 药品信息分页数据
     */
    IPage<Medicine> selectMedicineList(Page<Medicine> page, @Param("query") MedicineQuery query);

    /**
     * 查询即将过期的药品列表
     *
     * @param expirationDate 过期日期
     * @return 药品列表
     */
    List<Medicine> selectExpiringMedicines(@Param("expirationDate") Date expirationDate);
} 
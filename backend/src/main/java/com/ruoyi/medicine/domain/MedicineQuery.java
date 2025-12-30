package com.ruoyi.medicine.domain;

import com.ruoyi.medicine.common.PageQuery;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * 药品查询参数
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class MedicineQuery extends PageQuery {
    /**
     * 药品名称或成分（模糊查询）
     */
    private String keyword;

    /**
     * 药品分类（0-处方药，1-非处方药/OTC）
     */
    private Integer category;

    /**
     * 生产厂家
     */
    private String manufacturer;

    /**
     * 库存状态（0-无库存，1-低库存，2-有库存）
     */
    private Integer stockStatus;

    /**
     * 开始日期
     */
    private String beginDate;

    /**
     * 结束日期
     */
    private String endDate;
} 
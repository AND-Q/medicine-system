package com.ruoyi.medicine.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableLogic;
import com.baomidou.mybatisplus.annotation.TableName;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 * 药品信息实体类
 */
@Data
@TableName("medicine")
public class Medicine implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 药品ID
     */
    @TableId(value = "medicine_id", type = IdType.AUTO)
    private Long medicineId;

    /**
     * 药品名称
     */
    @NotBlank(message = "药品名称不能为空")
    private String medicineName;

    /**
     * 药品分类（0-处方药，1-非处方药/OTC）
     */
    @NotNull(message = "药品分类不能为空")
    private Integer category;

    /**
     * 药品规格
     */
    private String specification;

    /**
     * 生产厂家
     */
    private String manufacturer;

    /**
     * 批准文号
     */
    private String approvalNumber;

    /**
     * 药品成分
     */
    private String ingredients;

    /**
     * 适应症
     */
    private String indications;

    /**
     * 用法用量
     */
    private String dosage;

    /**
     * 不良反应
     */
    private String adverseReactions;

    /**
     * 禁忌
     */
    private String contraindications;

    /**
     * 注意事项
     */
    private String precautions;

    /**
     * 药品单价
     */
    private BigDecimal price;

    /**
     * 库存数量
     */
    @Min(value = 0, message = "库存数量不能小于0")
    private Integer stock;

    /**
     * 生产日期
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date productionDate;

    /**
     * 有效期至
     */
    @DateTimeFormat(pattern = "yyyy-MM-dd")
    private Date expirationDate;

    /**
     * 存储条件
     */
    private String storageConditions;

    /**
     * 备注
     */
    private String remark;

    /**
     * 创建者
     */
    private String createBy;

    /**
     * 创建时间
     */
    private Date createTime;

    /**
     * 更新者
     */
    private String updateBy;

    /**
     * 更新时间
     */
    private Date updateTime;

    /**
     * 删除标志（0代表存在 1代表删除）
     */
    @TableLogic
    private Integer delFlag;
} 
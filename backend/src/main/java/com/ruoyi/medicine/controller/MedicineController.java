package com.ruoyi.medicine.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.ruoyi.medicine.common.ExcelUtil;
import com.ruoyi.medicine.common.R;
import com.ruoyi.medicine.domain.Medicine;
import com.ruoyi.medicine.domain.MedicineQuery;
import com.ruoyi.medicine.service.IMedicineService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.net.URLEncoder;
import java.util.List;

/**
 * 药品信息控制器
 */
@RestController
@RequestMapping("/medicine")
public class MedicineController {
    private static final Logger log = LoggerFactory.getLogger(MedicineController.class);
    
    @Autowired
    private IMedicineService medicineService;

    /**
     * 获取药品列表
     */
    @GetMapping("/list")
    public R<IPage<Medicine>> list(MedicineQuery query) {
        IPage<Medicine> page = medicineService.selectMedicineList(query);
        return R.ok(page);
    }

    /**
     * 获取药品详细信息
     */
    @GetMapping("/{medicineId}")
    public R<Medicine> getInfo(@PathVariable Long medicineId) {
        return R.ok(medicineService.selectMedicineById(medicineId));
    }

    /**
     * 新增药品
     */
    @PostMapping
    public R<Boolean> add(@Validated @RequestBody Medicine medicine) {
        return medicineService.insertMedicine(medicine) ? R.ok() : R.fail("新增药品失败");
    }

    /**
     * 修改药品
     */
    @PutMapping
    public R<Boolean> edit(@Validated @RequestBody Medicine medicine) {
        return medicineService.updateMedicine(medicine) ? R.ok() : R.fail("修改药品失败");
    }

    /**
     * 删除药品
     */
    @DeleteMapping("/{medicineIds}")
    public R<Boolean> remove(@PathVariable Long[] medicineIds) {
        return medicineService.deleteMedicineByIds(medicineIds) ? R.ok() : R.fail("删除药品失败");
    }

    /**
     * 导出药品信息
     */
    @PostMapping("/export")
    public void export(MedicineQuery query, HttpServletResponse response) throws IOException {
        try {
            query.setPageSize(Integer.MAX_VALUE);
            IPage<Medicine> page = medicineService.selectMedicineList(query);
            List<Medicine> list = page.getRecords();
            
            // 设置响应头，防止中文乱码
            response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            response.setCharacterEncoding("utf-8");
            String fileName = URLEncoder.encode("药品数据", "UTF-8") + ".xlsx";
            response.setHeader("Content-disposition", "attachment;filename=" + fileName);
            // 添加额外的响应头防止缓存
            response.setHeader("Pragma", "no-cache");
            response.setHeader("Cache-Control", "no-cache");
            
            ExcelUtil<Medicine> util = new ExcelUtil<>(Medicine.class);
            util.exportExcel(list, "药品数据", "药品信息", response);
        } catch (Exception e) {
            log.error("导出Excel异常", e);
            response.reset();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            response.getWriter().println("{\"code\":500,\"msg\":\"导出Excel失败：" + e.getMessage() + "\"}");
        }
    }

    /**
     * 获取即将过期的药品列表
     */
    @GetMapping("/expiring")
    public R<List<Medicine>> expiringList(@RequestParam(defaultValue = "30") Integer days) {
        List<Medicine> list = medicineService.selectExpiringMedicines(days);
        return R.ok(list);
    }
} 
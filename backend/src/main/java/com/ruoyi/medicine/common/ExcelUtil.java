package com.ruoyi.medicine.common;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Excel导出工具类
 */
public class ExcelUtil<T> {
    private static final Logger log = LoggerFactory.getLogger(ExcelUtil.class);

    /**
     * Excel sheet最大行数，默认65536
     */
    public static final int sheetSize = 65536;

    /**
     * 工作表名称
     */
    private String sheetName;

    /**
     * 导出类型（EXPORT:导出数据；IMPORT：导入模板）
     */
    private String type;

    /**
     * 工作薄对象
     */
    private Workbook wb;

    /**
     * 工作表对象
     */
    private Sheet sheet;

    /**
     * 样式列表
     */
    private Map<String, CellStyle> styles;

    /**
     * 导出数据列表
     */
    private List<T> list;

    /**
     * 注解列表
     */
    private List<Field> fields;

    /**
     * 当前行号
     */
    private int rownum;

    /**
     * 标题
     */
    private String title;

    /**
     * 最大高度
     */
    private short maxHeight;

    /**
     * 统计列表
     */
    private Map<Integer, Double> statistics = new java.util.HashMap<>();

    /**
     * 数字格式
     */
    private static final DecimalFormat DOUBLE_FORMAT = new DecimalFormat("######0.00");

    /**
     * 实体对象
     */
    public Class<T> clazz;

    public ExcelUtil(Class<T> clazz) {
        this.clazz = clazz;
    }

    /**
     * 导出Excel
     *
     * @param list      导出数据集合
     * @param sheetName 工作表的名称
     * @param title     标题
     * @param response  响应对象
     * @throws IOException
     */
    public void exportExcel(List<T> list, String sheetName, String title, HttpServletResponse response) throws IOException {
        log.info("开始导出Excel，数据量：{}，工作表名称：{}", list.size(), sheetName);
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
        response.setCharacterEncoding("utf-8");
        
        try {
            this.init(list, sheetName, title);
            String fileName = URLEncoder.encode(sheetName, "UTF-8") + ".xlsx";
            response.setHeader("Content-disposition", "attachment;filename=" + fileName);
            // 添加额外的响应头防止缓存
            response.setHeader("Pragma", "no-cache");
            response.setHeader("Cache-Control", "no-cache");
            
            log.debug("初始化Excel导出参数完成");
            
            try (OutputStream out = response.getOutputStream()) {
                // 创建工作簿
                log.debug("创建工作簿");
                wb = new XSSFWorkbook();
                // 创建工作表
                log.debug("创建工作表: {}", sheetName);
                sheet = wb.createSheet(sheetName);
                // 创建标题行
                log.debug("创建标题行");
                createTitleRow();
                // 创建内容行
                log.debug("创建内容行，数据量：{}", list.size());
                createContentRows();
                // 输出文件
                log.debug("写入Excel文件到输出流");
                wb.write(out);
                out.flush(); // 确保数据被写入
                log.info("Excel导出成功，数据量：{}", list.size());
            } catch (Exception e) {
                log.error("导出Excel异常", e);
                throw new IOException("导出Excel失败：" + e.getMessage(), e);
            }
        } catch (Exception e) {
            log.error("导出Excel初始化异常", e);
            response.reset();
            response.setContentType("application/json");
            response.setCharacterEncoding("utf-8");
            response.getWriter().println("{\"code\":500,\"msg\":\"导出Excel失败：" + e.getMessage() + "\"}");
        }
    }

    /**
     * 初始化参数
     */
    private void init(List<T> list, String sheetName, String title) {
        if (list == null) {
            throw new IllegalArgumentException("导出数据不能为空！");
        }
        this.list = list;
        this.sheetName = sheetName;
        this.title = title;
        this.type = "EXPORT";
        this.rownum = 0;
        this.maxHeight = (short) 400;
        // 获取所有字段
        fields = new java.util.ArrayList<>();
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true); // 确保可以访问私有字段
            fields.add(field);
        }
    }

    /**
     * 创建标题行
     */
    private void createTitleRow() {
        try {
            // 创建第一行作为标题行
            log.debug("开始创建标题行");
            Row titleRow = sheet.createRow(rownum++);
            titleRow.setHeight(maxHeight);
            
            // 设置列宽
            for (int i = 0; i < fields.size(); i++) {
                sheet.setColumnWidth(i, 20 * 256);
            }
            
            // 创建标题单元格
            CellStyle style = wb.createCellStyle();
            style.setAlignment(HorizontalAlignment.CENTER);
            style.setVerticalAlignment(VerticalAlignment.CENTER);
            Font font = wb.createFont();
            font.setBold(true);
            font.setFontHeightInPoints((short) 12);
            style.setFont(font);
            
            // 创建列头
            AtomicInteger index = new AtomicInteger();
            fields.forEach(field -> {
                Cell cell = titleRow.createCell(index.getAndIncrement());
                cell.setCellValue(field.getName());
                cell.setCellStyle(style);
            });
            log.debug("标题行创建完成，共{}列", fields.size());
        } catch (Exception e) {
            log.error("创建标题行异常", e);
            throw e;
        }
    }

    /**
     * 创建内容行
     */
    private void createContentRows() {
        try {
            // 创建内容行
            log.debug("开始创建内容行");
            CellStyle style = wb.createCellStyle();
            style.setAlignment(HorizontalAlignment.CENTER);
            style.setVerticalAlignment(VerticalAlignment.CENTER);
            
            // 遍历数据
            int rowCount = 0;
            for (T item : list) {
                Row row = sheet.createRow(rownum++);
                row.setHeight(maxHeight);
                
                AtomicInteger index = new AtomicInteger();
                fields.forEach(field -> {
                    Cell cell = row.createCell(index.getAndIncrement());
                    cell.setCellStyle(style);
                    try {
                        field.setAccessible(true);
                        Object value = field.get(item);
                        setCellValue(cell, value);
                    } catch (Exception e) {
                        log.error("设置单元格值异常，字段：{}，错误：{}", field.getName(), e.getMessage());
                        cell.setCellValue("ERROR");
                    }
                });
                rowCount++;
                if (rowCount % 100 == 0) {
                    log.debug("已创建{}行数据", rowCount);
                }
            }
            log.debug("内容行创建完成，共{}行", rowCount);
        } catch (Exception e) {
            log.error("创建内容行异常", e);
            throw e;
        }
    }

    /**
     * 设置单元格值
     */
    private void setCellValue(Cell cell, Object value) {
        if (value == null) {
            cell.setCellValue("");
        } else if (value instanceof Date) {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
            cell.setCellValue(sdf.format((Date) value));
        } else {
            cell.setCellValue(value.toString());
        }
    }
} 